# Huyen Co: one-time signing setup on Windows PowerShell 5.1+
# Run only on a trusted computer, using the owner's GitHub account.
[CmdletBinding()]
param()
$ErrorActionPreference = 'Stop'
$repo = 'hungthai56/huyen-co-android'
$aliasName = 'huyenco'
$folder = Join-Path $env:LOCALAPPDATA 'HuyenCo\Signing'
$key = Join-Path $folder 'huyen-co-release.jks'

function Find-Gh {
    $c = Get-Command gh.exe -ErrorAction SilentlyContinue
    if ($c) { return $c.Source }
    $p = Join-Path $env:ProgramFiles 'GitHub CLI\gh.exe'
    if (Test-Path $p) { return $p }
}
function Find-Keytool {
    if ($env:JAVA_HOME) {
        $p = Join-Path $env:JAVA_HOME 'bin\keytool.exe'
        if (Test-Path $p) { return $p }
    }
    $c = Get-Command keytool.exe -ErrorAction SilentlyContinue
    if ($c) { return $c.Source }
    $patterns = @(
        "$env:ProgramFiles\Eclipse Adoptium\jdk*\bin\keytool.exe",
        "$env:ProgramFiles\Microsoft\jdk*\bin\keytool.exe",
        "$env:ProgramFiles\Java\jdk*\bin\keytool.exe",
        "$env:ProgramFiles\Android\Android Studio\jbr\bin\keytool.exe"
    )
    foreach ($pattern in $patterns) {
        $p = Get-ChildItem -Path $pattern -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($p) { return $p.FullName }
    }
}
function Install-Tool([string]$id, [string]$label) {
    if (-not (Get-Command winget.exe -ErrorAction SilentlyContinue)) {
        throw "Install $label manually and reopen PowerShell. WinGet is unavailable."
    }
    if ((Read-Host "Install $label using WinGet? (Y/N)") -notmatch '^[Yy]$') { throw "Setup stopped." }
    & winget install --id $id --exact --source winget --accept-package-agreements --accept-source-agreements
    if ($LASTEXITCODE -ne 0) { throw "$label installation failed. Reopen PowerShell after installing it manually." }
    $env:Path = [Environment]::GetEnvironmentVariable('Path','Machine') + ';' + [Environment]::GetEnvironmentVariable('Path','User') + ';' + $env:Path
}
function Read-Secret([string]$prompt) {
    $secure = Read-Host $prompt -AsSecureString
    $ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
    try { return [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr) }
    finally { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr); $secure.Dispose() }
}
function Set-RepoSecret([string]$name, [string]$value) {
    # No secrets in command arguments, terminal history or temporary plaintext files.
    $psi = New-Object System.Diagnostics.ProcessStartInfo
    $psi.FileName = $gh
    $psi.Arguments = "secret set $name --repo $repo"
    $psi.UseShellExecute = $false
    $psi.RedirectStandardInput = $true
    $proc = [System.Diagnostics.Process]::Start($psi)
    try {
        $proc.StandardInput.Write($value)
        $proc.StandardInput.Close()
        $proc.WaitForExit()
        if ($proc.ExitCode -ne 0) { throw "Could not set $name. Existing local key is preserved." }
    } finally { $proc.Dispose() }
    Write-Host "Configured $name" -ForegroundColor Green
}

Write-Host 'HUYEN CO - SIGNING SETUP' -ForegroundColor Cyan
Write-Host "Repository: $repo"
Write-Host "Key location: $key"
Write-Host 'Do not share your signing key, password or GitHub login code.'

$gh = Find-Gh
if (-not $gh) { Install-Tool 'GitHub.cli' 'GitHub CLI'; $gh = Find-Gh }
if (-not $gh) { throw 'GitHub CLI not found. Reopen PowerShell and rerun.' }
$keytool = Find-Keytool
if (-not $keytool) { Install-Tool 'EclipseAdoptium.Temurin.17.JDK' 'Java JDK 17'; $keytool = Find-Keytool }
if (-not $keytool) { throw 'keytool not found. Reopen PowerShell and rerun.' }

# Never use an unexpected GH_TOKEN in the current shell.
if ($env:GH_TOKEN -or $env:GITHUB_TOKEN) { throw 'Open a normal PowerShell window without GH_TOKEN/GITHUB_TOKEN and rerun.' }
& $gh auth status --hostname github.com
if ($LASTEXITCODE -ne 0) {
    & $gh auth login --hostname github.com --web --git-protocol https
    if ($LASTEXITCODE -ne 0) { throw 'GitHub login failed.' }
}
$login = (& $gh api user --jq '.login')
if ($LASTEXITCODE -ne 0 -or $login -ne 'hungthai56') { throw 'Wrong GitHub account. Sign in as hungthai56 (gh auth switch or gh auth login).' }
$admin = (& $gh api "repos/$repo" --jq '.permissions.admin')
if ($LASTEXITCODE -ne 0 -or "$admin" -ne 'true') { throw 'Repository admin permission is required.' }

# This is first-release setup, not a signing-key rotation tool.
$releases = & $gh api "repos/$repo/releases?per_page=1" --jq 'length'
if ($LASTEXITCODE -ne 0) { throw 'Unable to check existing releases.' }
if ([int]$releases -gt 0) { throw 'A release already exists. Do not replace its signing key. Restore the original key instead.' }

$existing = & $gh secret list --repo $repo
if ($LASTEXITCODE -ne 0) { throw 'Unable to check repository secrets.' }
$existingSigning = ($existing -match '^ANDROID_(KEYSTORE_BASE64|STORE_PASSWORD|KEY_ALIAS|KEY_PASSWORD)\s')
if ($existingSigning -and -not (Test-Path $key)) {
    throw 'Signing secrets already exist but the original local key is missing. Restore the original key; do not generate a new key.'
}
if ($existingSigning) {
    if ((Read-Host 'Existing signing secrets found. Reuse the ORIGINAL local key and update secrets? (Y/N)') -notmatch '^[Yy]$') { throw 'Setup stopped.' }
}
New-Item -ItemType Directory -Path $folder -Force | Out-Null
$password = $null
$confirm = $null
try {
    $password = Read-Secret 'Signing password (at least 16 ASCII letters/digits; save it in your password manager)'
    if ($password -notmatch '^[A-Za-z0-9]{16,}$') { throw 'Use at least 16 ASCII letters/digits. Prefer a random password.' }
    if (-not (Test-Path $key)) {
        $confirm = Read-Secret 'Confirm signing password'
        if ($password -cne $confirm) { throw 'Passwords do not match.' }
        $env:HUYENCO_KEY_PASSWORD = $password
        & $keytool -genkeypair -alias $aliasName -keyalg RSA -keysize 2048 -validity 10000 -storetype PKCS12 -keystore $key -storepass:env HUYENCO_KEY_PASSWORD -keypass:env HUYENCO_KEY_PASSWORD -dname 'CN=Huyen Co, O=HungIT, C=VN'
        if ($LASTEXITCODE -ne 0) { throw 'Key generation failed.' }
    } else { $env:HUYENCO_KEY_PASSWORD = $password }
    & $keytool -list -keystore $key -storepass:env HUYENCO_KEY_PASSWORD -alias $aliasName
    if ($LASTEXITCODE -ne 0) { throw 'Cannot unlock original key. Check password.' }
    Set-RepoSecret 'ANDROID_KEYSTORE_BASE64' ([Convert]::ToBase64String([IO.File]::ReadAllBytes($key)))
    Set-RepoSecret 'ANDROID_STORE_PASSWORD' $password
    Set-RepoSecret 'ANDROID_KEY_ALIAS' $aliasName
    Set-RepoSecret 'ANDROID_KEY_PASSWORD' $password
    & $gh workflow run android.yml --ref main --repo $repo -f publish=true
    if ($LASTEXITCODE -ne 0) { throw 'Secrets configured. Trigger Android CI manually from GitHub Actions.' }
    Write-Host 'Setup completed. Signed build requested.' -ForegroundColor Green
    Write-Host "Back up this key securely: $key"
    Write-Host 'Keep the signing password separately. Never upload the key to Git.'
    Start-Process "https://github.com/$repo/actions"
} finally {
    Remove-Item Env:HUYENCO_KEY_PASSWORD -ErrorAction SilentlyContinue
    $password = $null; $confirm = $null
}
