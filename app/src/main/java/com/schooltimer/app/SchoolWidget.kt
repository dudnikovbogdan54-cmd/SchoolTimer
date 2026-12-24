package com.schooltimer.app

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.time.LocalDateTime
import java.time.Duration

class SchoolWidget:AppWidgetProvider(){
 override fun onUpdate(context:Context,manager:AppWidgetManager,ids:IntArray){ids.forEach{update(context,manager,it)}}
 companion object{
  fun update(c:Context,m:AppWidgetManager,id:Int){
   val now=LocalDateTime.now(); val active=Schedule.current(c,now); val next=Schedule.next(c,now)
   val slot=active?:next
   val views=RemoteViews(c.packageName,R.layout.widget_school)
   if(slot==null){
    views.setTextViewText(R.id.status,if(Schedule.count(c,now.dayOfWeek.value-1)==0)"Сегодня уроков нет" else "Уроки на сегодня закончились")
    views.setTextViewText(R.id.countdown,"Отдыхай!")
    views.setProgressBar(R.id.progress,100,0,false)
   }else{
    val remaining=Duration.between(now,slot.end).seconds.coerceAtLeast(0)
    val mm=remaining/60;val ss=remaining%60
    views.setTextViewText(R.id.status,if(active!=null)slot.title else "Далее: ${slot.title}")
    views.setTextViewText(R.id.countdown,String.format("%02d:%02d",mm,ss))
    val total=Duration.between(slot.start,slot.end).seconds.coerceAtLeast(1)
    val elapsed=(total-remaining).coerceIn(0,total)
    views.setProgressBar(R.id.progress,100,(elapsed*100/total).toInt(),false)
   }
   m.updateAppWidget(id,views)
  }
 }
}
