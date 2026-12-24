package com.schooltimer.app

import android.content.Context
import java.time.*

data class Slot(val title:String, val start:LocalDateTime, val end:LocalDateTime, val lesson:Boolean)

object Schedule {
    private val defaults = intArrayOf(6,6,6,7,6,0,0)
    fun count(c:Context, day:Int)=c.getSharedPreferences("schedule",0).getInt("d$day", defaults[day])
    fun setCount(c:Context,day:Int,n:Int)=c.getSharedPreferences("schedule",0).edit().putInt("d$day",n.coerceIn(0,12)).apply()
    fun breakLength(c:Context, after:Int):Int=c.getSharedPreferences("schedule",0).getInt("b$after",5).coerceIn(0,60)
    fun setBreak(c:Context,after:Int,n:Int)=c.getSharedPreferences("schedule",0).edit().putInt("b$after",n.coerceIn(0,60)).apply()
    fun slots(c:Context,date:LocalDate):List<Slot>{
        val n=count(c,date.dayOfWeek.value-1)
        if(n==0)return emptyList()
        var t=date.atTime(8,30)
        val out= mutableListOf<Slot>()
        repeat(n){i->
            val end=t.plusMinutes(40)
            out+=Slot("Урок ${i+1}",t,end,true); t=end
            if(i<n-1){val e=t.plusMinutes(breakLength(c,i));out+=Slot("Перемена",t,e,false);t=e}
        }
        return out
    }
    fun current(c:Context,now:LocalDateTime):Slot?=slots(c,now.toLocalDate()).firstOrNull{!now.isBefore(it.start)&&now.isBefore(it.end)}
    fun next(c:Context,now:LocalDateTime):Slot?=slots(c,now.toLocalDate()).firstOrNull{now.isBefore(it.start)}
}
