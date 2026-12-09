package vn.hungit.huyenco

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.view.Surface as AndroidSurface
import androidx.activity.ComponentActivity
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.*

private val Good get()=UiPalette.good
private val Bad get()=UiPalette.bad
private enum class FengTab(val title:String){ HOUSE("Hướng nhà"), COMPASS("La bàn"), RULER("Lỗ Ban"), AGE("Tuổi làm nhà"), PAIR("Hợp tuổi"), NAP("Nạp âm") }

@Composable internal fun FengShuiScreen(initialTab:String?=null){
    Header("Phong thủy & Hợp tuổi","Tra cứu theo từng phương pháp cổ truyền")
    var name by rememberSaveable{mutableStateOf(FengTab.entries.firstOrNull{it.name==initialTab&&it!=FengTab.RULER&&it!=FengTab.NAP}?.name?:FengTab.HOUSE.name)}
    val tab=FengTab.entries.firstOrNull{it.name==name&&it!=FengTab.RULER&&it!=FengTab.NAP}?:FengTab.HOUSE
    FengTab.entries.filter{it!=FengTab.RULER&&it!=FengTab.NAP}.chunked(2).forEach{row->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(8.dp)){
            row.forEach{t->FilterChip(tab==t,{name=t.name},{Text(t.title)},modifier=Modifier.weight(1f))}
        }
    }
    val holder=androidx.compose.runtime.saveable.rememberSaveableStateHolder()
    holder.SaveableStateProvider(name){
        when(tab){
            FengTab.HOUSE->ClassicalDirectionPanel()
            FengTab.COMPASS->CompassScreen()
            FengTab.RULER->UnavailableFeature("Thước Lỗ Ban")
            FengTab.AGE->ClassicalHouseAgeScreen()
            FengTab.PAIR->ClassicalMarriagePanel()
            FengTab.NAP->UnavailableFeature("Nạp âm")
        }
    }
    Text("Các phép tra cứu phản ánh quy ước phong tục, không bảo đảm kết quả đời sống. Quy tắc bổ sung được ghi riêng với cổ thư.",color=Muted,fontSize=12.sp)
}
@Composable private fun DirectionWheel(fortunes:Map<FengShuiEngine.Direction,FengShuiEngine.Fortune>?,bearing:Double?){
    BoxWithConstraints(Modifier.fillMaxWidth().aspectRatio(1f).background(Ink,RoundedCornerShape(20.dp)).padding(16.dp)){
        Canvas(Modifier.fillMaxSize()){
            val r=size.minDimension*.39f
            if(fortunes!=null)FengShuiEngine.Direction.entries.forEach{d->
                val f=fortunes.getValue(d)
                drawArc(if(f.good)Good.copy(alpha=.23f)else Bad.copy(alpha=.22f),d.bearing-112.5f,45f,true,
                    topLeft=Offset(center.x-r,center.y-r),size=androidx.compose.ui.geometry.Size(r*2,r*2))
            }
            drawCircle(Gold,r,style=Stroke(1.4.dp.toPx()))
            drawCircle(Gold.copy(alpha=.45f),r*.85f,style=Stroke(1.dp.toPx()))
            for(i in 0 until 72)rotate(i*5f){
                drawLine(Gold.copy(alpha=if(i%9==0)1f else .45f),Offset(center.x,center.y-r),Offset(center.x,center.y-r+if(i%9==0)12.dp.toPx() else 5.dp.toPx()),1.dp.toPx())
            }
            if(bearing!=null)rotate(bearing.toFloat()){
                drawLine(Gold,center,Offset(center.x,center.y-r*.78f),4.dp.toPx())
                drawCircle(Gold,5.dp.toPx())
            }else drawCircle(Gold.copy(alpha=.6f),r*.15f,style=Stroke(1.dp.toPx()))
        }
        val labels=listOf("B","ĐB","Đ","ĐN","N","TN","T","TB")
        labels.forEachIndexed{i,label->
            val angle=Math.toRadians(i*45.0)
            Box(Modifier.offset(maxWidth*(.5f+.46f*sin(angle).toFloat())-14.dp,maxHeight*(.5f-.46f*cos(angle).toFloat())-12.dp).size(28.dp,24.dp),contentAlignment=Alignment.Center){
                Text(label,color=Gold,fontSize=12.sp,fontWeight=FontWeight.Bold)
            }
        }
    }
}
@Composable private fun CompassScreen(){
    val context=LocalContext.current
    val activity=context as? ComponentActivity
    val manager=remember(context){context.getSystemService(Context.SENSOR_SERVICE) as SensorManager}
    val sensor=remember(manager){manager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)?:manager.getDefaultSensor(Sensor.TYPE_GEOMAGNETIC_ROTATION_VECTOR)}
    var live by remember{mutableStateOf<Double?>(null)}
    var unreliable by remember{mutableStateOf(false)}
    var active by remember{mutableStateOf(false)}
    var manual by rememberSaveable{mutableStateOf(sensor==null)}
    var input by rememberSaveable{mutableStateOf("0")}
    DisposableEffect(sensor,manual,activity){
        live=null;unreliable=false;active=false
        val listener=object:SensorEventListener{
            override fun onAccuracyChanged(sensor:Sensor?,accuracy:Int){unreliable=accuracy==SensorManager.SENSOR_STATUS_UNRELIABLE || accuracy==SensorManager.SENSOR_STATUS_ACCURACY_LOW}
            override fun onSensorChanged(event:SensorEvent){
                val matrix=FloatArray(9);val mapped=FloatArray(9);val angles=FloatArray(3)
                SensorManager.getRotationMatrixFromVector(matrix,event.values)
                @Suppress("DEPRECATION")
                val axes=when(activity?.windowManager?.defaultDisplay?.rotation){
                    AndroidSurface.ROTATION_90->SensorManager.AXIS_Y to SensorManager.AXIS_MINUS_X
                    AndroidSurface.ROTATION_180->SensorManager.AXIS_MINUS_X to SensorManager.AXIS_MINUS_Y
                    AndroidSurface.ROTATION_270->SensorManager.AXIS_MINUS_Y to SensorManager.AXIS_X
                    else->SensorManager.AXIS_X to SensorManager.AXIS_Y
                }
                if(!SensorManager.remapCoordinateSystem(matrix,axes.first,axes.second,mapped))return
                SensorManager.getOrientation(mapped,angles)
                val degrees=Math.toDegrees(angles[0].toDouble())
                if(degrees.isFinite())live=FengShuiEngine.normalizeBearing(degrees)
            }
        }
        fun start(){if(!manual&&sensor!=null&&!active)active=manager.registerListener(listener,sensor,SensorManager.SENSOR_DELAY_UI)}
        fun stop(){manager.unregisterListener(listener);active=false;live=null}
        val observer=LifecycleEventObserver{_,event->when(event){
            Lifecycle.Event.ON_RESUME->start()
            Lifecycle.Event.ON_PAUSE->stop()
            else->Unit
        }}
        activity?.lifecycle?.addObserver(observer)
        if(activity?.lifecycle?.currentState?.isAtLeast(Lifecycle.State.RESUMED)==true)start()
        onDispose{activity?.lifecycle?.removeObserver(observer);manager.unregisterListener(listener)}
    }
    val bearing=if(manual)input.replace(',','.').toDoubleOrNull()?.takeIf{it.isFinite()&&it>=0&&it<360}else live
    Panel{
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
            FilterChip(!manual,{manual=false},{Text("Cảm biến")},enabled=sensor!=null)
            FilterChip(manual,{manual=true},{Text("Nhập góc")})
        }
        if(manual)OutlinedTextField(input,{input=it.take(10)},label={Text("Góc phương vị 0–359,99°")},singleLine=true,modifier=Modifier.fillMaxWidth(),keyboardOptions=androidx.compose.foundation.text.KeyboardOptions(keyboardType=androidx.compose.ui.text.input.KeyboardType.Decimal))
        DirectionWheel(null,bearing)
        if(bearing!=null){
            Text("%.1f°".format(bearing),color=Gold,fontSize=36.sp,fontWeight=FontWeight.Bold)
            Text(FengShuiEngine.direction(bearing).label,fontSize=22.sp)
        }else Text(if(manual)"Góc không hợp lệ." else if(sensor==null)"Thiết bị không hỗ trợ la bàn." else "Chưa có số đo cảm biến.",color=Muted)
        if(!manual&&unreliable)Text("Cảm biến có độ tin cậy thấp. Hiệu chỉnh theo hình số 8, tránh kim loại và nam châm.",color=Bad,fontSize=13.sp)
        Text(if(manual)"Chế độ nhập tay, không phải số đo cảm biến." else "Phương vị theo Bắc từ. Đặt điện thoại nằm ngang, hướng cạnh trên về phía cần đo; không dùng làm thiết bị khảo sát xây dựng.",color=Muted,fontSize=12.sp)
    }
    ClassicalDirectionPanel(bearing)
}
