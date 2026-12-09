package vn.hungit.huyenco
import android.content.Context
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import android.net.Uri
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

data class Release(val tag:String,val url:String,val notes:String)
object Updater {
    private const val API="https://api.github.com/repos/hungthai56/huyen-co-android/releases/latest"
    private const val PREFIX="https://github.com/hungthai56/huyen-co-android/releases/download/"
    private fun connect(url:String):HttpURLConnection = (URL(url).openConnection() as HttpURLConnection).apply {
        connectTimeout=15000; readTimeout=30000
        setRequestProperty("User-Agent","HuyenCo-Android")
    }
    private fun parts(v:String)=v.removePrefix("v").split(".").map { it.toIntOrNull() ?: 0 }
    private fun newer(a:String,b:String):Boolean {
        val x=parts(a); val y=parts(b)
        for(i in 0..2){val c=x.getOrElse(i){0}.compareTo(y.getOrElse(i){0}); if(c!=0)return c>0}
        return false
    }
    suspend fun check():Release?=withContext(Dispatchers.IO){
        val c=connect(API)
        try {
            if(c.responseCode==404)return@withContext null
            check(c.responseCode==200){"Không thể kiểm tra phiên bản (HTTP ${c.responseCode})"}
            val j=JSONObject(c.inputStream.bufferedReader().use{it.readText()})
            val tag=j.getString("tag_name")
            if(!tag.matches(Regex("v[0-9]+\\.[0-9]+\\.[0-9]+")) || !newer(tag,BuildConfig.VERSION_NAME))return@withContext null
            val assets=j.getJSONArray("assets")
            for(i in 0 until assets.length()){
                val a=assets.getJSONObject(i)
                val u=a.getString("browser_download_url")
                if(a.getString("name")=="HuyenCo.apk" && u==PREFIX+tag+"/HuyenCo.apk")return@withContext Release(tag,u,j.optString("body"))
            }
            error("Bản phát hành chưa có APK")
        }finally{c.disconnect()}
    }
    suspend fun download(context:Context,release:Release):File=withContext(Dispatchers.IO){
        require(release.tag.matches(Regex("v[0-9]+\\.[0-9]+\\.[0-9]+")) && release.url==PREFIX+release.tag+"/HuyenCo.apk" && newer(release.tag,BuildConfig.VERSION_NAME))
        val dir=File(context.cacheDir,"updates").apply{mkdirs()}
        val file=File(dir,"HuyenCo.apk"); val tmp=File(dir,"HuyenCo.tmp")
        val c=connect(release.url)
        try {
            check(c.responseCode==200){"Không tải được APK"}
            c.inputStream.use { input -> tmp.outputStream().use { output ->
                val buf=ByteArray(32768); var total=0L
                while(true){
                    val n=input.read(buf);if(n<0)break
                    total+=n
                    require(total<=150L*1024*1024){"APK vượt giới hạn 150 MB"}
                    output.write(buf,0,n)
                }
            } }
            check(tmp.length()>0)
            validateArchive(context,tmp,release.tag.removePrefix("v"))
            if(file.exists())file.delete()
            check(tmp.renameTo(file))
            file
        }finally{c.disconnect();tmp.delete()}
    }
    @Suppress("DEPRECATION")
    private fun validateArchive(context:Context,file:File,expectedVersion:String?=null){
        val pm=context.packageManager
        val flags=if(Build.VERSION.SDK_INT>=28)PackageManager.GET_SIGNING_CERTIFICATES else PackageManager.GET_SIGNATURES
        val candidate=pm.getPackageArchiveInfo(file.absolutePath,flags)?:error("APK không hợp lệ")
        val installed=pm.getPackageInfo(context.packageName,flags)
        fun code(p:PackageInfo)=if(Build.VERSION.SDK_INT>=28)p.longVersionCode else p.versionCode.toLong()
        fun signers(p:PackageInfo)=if(Build.VERSION.SDK_INT>=28)p.signingInfo?.apkContentsSigners?.map{it.toCharsString()}?.toSet().orEmpty() else p.signatures?.map{it.toCharsString()}?.toSet().orEmpty()
        require(candidate.packageName==context.packageName){"APK không đúng ứng dụng"}
        require(code(candidate)>code(installed)){"APK không phải bản mới hơn"}
        if(expectedVersion!=null)require(candidate.versionName==expectedVersion){"Phiên bản APK không khớp bản phát hành"}
        val current=signers(installed)
        require(current.isNotEmpty()&&signers(candidate)==current){"APK khác chữ ký đang cài. Không thể cập nhật an toàn."}
    }
    fun install(context:Context,file:File){
        validateArchive(context,file)
        val uri=FileProvider.getUriForFile(context,context.packageName+".updates",file)
        context.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri,"application/vnd.android.package-archive")
            .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK))
    }
}
