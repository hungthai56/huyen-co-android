package vn.hungit.huyenco

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

class LunarWidget:AppWidgetProvider(){
    override fun onUpdate(context:Context,manager:AppWidgetManager,ids:IntArray){
        val date=LocalDate.now(ZoneOffset.ofHours(7))
        val facts=runCatching{AuspiciousEngine.day(date)}.getOrNull()
        val lunar=runCatching{VietCalendar.fromSolar(date)}.getOrNull()
        val open=PendingIntent.getActivity(context,0,Intent(context,MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        ids.forEach{id->
            val views=RemoteViews(context.packageName,R.layout.widget_lunar)
            views.setTextViewText(R.id.widget_date,date.format(DateTimeFormatter.ofPattern("EEEE · dd/MM",Locale("vi","VN"))))
            views.setTextViewText(R.id.widget_lunar,lunar?.let{"Âm "+it.day+"/"+it.month+if(it.leap)" nhuận" else ""}?: "Ngoài phạm vi lịch")
            views.setTextViewText(R.id.widget_can_chi,if(facts!=null)facts.canChi+" · "+(if(facts.isGood)"Hoàng đạo" else "Hắc đạo")else "Mở Huyền Cơ")
            views.setTextViewText(R.id.widget_hours,if(facts!=null)"Giờ tốt: "+facts.hours.filter{it.good}.joinToString(", "){ClassicEngine.branches[it.branch]}else "")
            views.setOnClickPendingIntent(R.id.widget_root,open)
            manager.updateAppWidget(id,views)
        }
    }
}
