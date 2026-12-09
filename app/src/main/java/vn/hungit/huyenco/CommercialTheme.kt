package vn.hungit.huyenco

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal enum class Appearance(val title:String){ DARK("Huyền ngọc"), LIGHT("Giấy ngà"), SYSTEM("Theo thiết bị") }
internal object UiPalette {
    var dark by mutableStateOf(true)
    val background get()=if(dark)Color(0xFF10241F) else Color(0xFFF5F1E8)
    val surface get()=if(dark)Color(0xFF20382F) else Color(0xFFFFFDF8)
    val accent get()=if(dark)Color(0xFFD8B779) else Color(0xFF785321)
    val text get()=if(dark)Color(0xFFF4E8D2) else Color(0xFF20382F)
    val muted get()=if(dark)Color(0xFFB2C1AF) else Color(0xFF59655C)
    val good get()=if(dark)Color(0xFFA9D7AA) else Color(0xFF21663C)
    val bad get()=if(dark)Color(0xFFF0A19A) else Color(0xFFA13136)
    val water get()=if(dark)Color(0xFFA8C8EA) else Color(0xFF245E96)
    val outline get()=if(dark)Color(0xFF526657) else Color(0xFFD9D3C5)
}
internal val Ink get()=UiPalette.background
internal val Jade get()=UiPalette.surface
internal val Gold get()=UiPalette.accent
internal val Paper get()=UiPalette.text
internal val Muted get()=UiPalette.muted
internal val LocalAppearance=compositionLocalOf{Appearance.DARK}
internal val LocalSetAppearance=compositionLocalOf<(Appearance)->Unit>{{}}
private fun readAppearance(c:Context)=runCatching{Appearance.valueOf(c.getSharedPreferences("huyen_co_ui",Context.MODE_PRIVATE).getString("appearance","DARK")?:"DARK")}.getOrDefault(Appearance.DARK)
internal fun initPalette(c:Context){
    val mode=readAppearance(c)
    UiPalette.dark=mode==Appearance.DARK||(mode==Appearance.SYSTEM&&(c.resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK)==android.content.res.Configuration.UI_MODE_NIGHT_YES)
}
@Composable internal fun CommercialTheme(content:@Composable ()->Unit){
    val c=LocalContext.current
    var appearance by remember{mutableStateOf(readAppearance(c))}
    val system=isSystemInDarkTheme()
    val dark=appearance==Appearance.DARK||(appearance==Appearance.SYSTEM&&system)
    SideEffect{if(UiPalette.dark!=dark)UiPalette.dark=dark}
    val bg=if(dark)Color(0xFF10241F)else Color(0xFFF5F1E8)
    val surface=if(dark)Color(0xFF20382F)else Color(0xFFFFFDF8)
    val accent=if(dark)Color(0xFFD8B779)else Color(0xFF785321)
    val fg=if(dark)Color(0xFFF4E8D2)else Color(0xFF20382F)
    val muted=if(dark)Color(0xFFB2C1AF)else Color(0xFF59655C)
    val error=if(dark)Color(0xFFF0A19A)else Color(0xFFA13136)
    val outline=if(dark)Color(0xFF526657)else Color(0xFFD9D3C5)
    val secondaryContainer=if(dark)Color(0xFF405044)else Color(0xFFE2E9DA)
    val scheme=if(dark)darkColorScheme(primary=accent,onPrimary=bg,background=bg,onBackground=fg,surface=surface,onSurface=fg,surfaceVariant=secondaryContainer,onSurfaceVariant=muted,secondary=muted,secondaryContainer=secondaryContainer,onSecondaryContainer=fg,error=error,outline=outline)
        else lightColorScheme(primary=accent,onPrimary=Color.White,background=bg,onBackground=fg,surface=surface,onSurface=fg,surfaceVariant=secondaryContainer,onSurfaceVariant=muted,secondary=muted,secondaryContainer=secondaryContainer,onSecondaryContainer=fg,error=error,outline=outline)
    val type=Typography(
        headlineSmall=TextStyle(fontFamily=FontFamily.Default,fontWeight=FontWeight.SemiBold,fontSize=24.sp,lineHeight=31.sp),
        titleLarge=TextStyle(fontFamily=FontFamily.Default,fontWeight=FontWeight.SemiBold,fontSize=20.sp,lineHeight=27.sp),
        titleMedium=TextStyle(fontWeight=FontWeight.Medium,fontSize=16.sp,lineHeight=22.sp),
        bodyLarge=TextStyle(fontSize=16.sp,lineHeight=23.sp),bodyMedium=TextStyle(fontSize=14.sp,lineHeight=21.sp),
        labelLarge=TextStyle(fontWeight=FontWeight.Medium,fontSize=14.sp,lineHeight=20.sp))
    CompositionLocalProvider(LocalAppearance provides appearance,LocalSetAppearance provides {a:Appearance->
        c.getSharedPreferences("huyen_co_ui",Context.MODE_PRIVATE).edit().putString("appearance",a.name).apply()
        appearance=a
    }){
        MaterialTheme(colorScheme=scheme,typography=type,shapes=Shapes(extraSmall=RoundedCornerShape(7.dp),small=RoundedCornerShape(12.dp),medium=RoundedCornerShape(16.dp),large=RoundedCornerShape(22.dp),extraLarge=RoundedCornerShape(28.dp)),content=content)
    }
}
@Composable internal fun AppearancePanel(){
    val mode=LocalAppearance.current
    val change=LocalSetAppearance.current
    Panel{
        Text("Giao diện",style=MaterialTheme.typography.titleLarge,color=Gold)
        Appearance.entries.forEach{a->
            androidx.compose.foundation.layout.Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically){
                RadioButton(selected=mode==a,onClick={change(a)})
                Text(a.title)
            }
        }
        Text("Lưu lựa chọn trên thiết bị.",fontSize=12.sp,color=Muted)
    }
}
