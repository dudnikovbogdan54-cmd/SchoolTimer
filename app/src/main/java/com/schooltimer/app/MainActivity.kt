package com.schooltimer.app

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import android.graphics.Color
import android.appwidget.AppWidgetManager

class MainActivity:Activity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  val root=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(22,28,22,22);setBackgroundColor(Color.rgb(8,25,43))}
  root.addView(TextView(this).apply{text="School Timer";textSize=26f;setTextColor(Color.WHITE)})
  root.addView(TextView(this).apply{text="Начало занятий — 08:30 · урок — 40 минут";textSize=14f;setTextColor(Color.LTGRAY);setPadding(0,8,0,18)})
  val days=listOf("Понедельник","Вторник","Среда","Четверг","Пятница","Суббота","Воскресенье")
  days.forEachIndexed{index,day->
   val row=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL}
   row.addView(TextView(this).apply{text=day;setTextColor(Color.WHITE);textSize=15f},LinearLayout.LayoutParams(0,-2,1f))
   val input=EditText(this).apply{setText(Schedule.count(this@MainActivity,index).toString());inputType=2;setTextColor(Color.WHITE);setHintTextColor(Color.GRAY);hint="0–12";setEms(3)}
   row.addView(input)
   val save=Button(this).apply{text="Сохранить";setOnClickListener{Schedule.setCount(this@MainActivity,index,input.text.toString().toIntOrNull()?:0);refreshWidgets();Toast.makeText(this@MainActivity,"Сохранено",Toast.LENGTH_SHORT).show()}}
   row.addView(save);root.addView(row)
  }
  root.addView(TextView(this).apply{text="Длительность перемен после уроков";setTextColor(Color.WHITE);textSize=18f;setPadding(0,20,0,8)})
  for(i in 0..10){
   val row=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL;gravity=Gravity.CENTER_VERTICAL}
   row.addView(TextView(this).apply{text="После урока ${i+1}";setTextColor(Color.WHITE)},LinearLayout.LayoutParams(0,-2,1f))
   val input=EditText(this).apply{setText(Schedule.breakLength(this@MainActivity,i).toString());inputType=2;setTextColor(Color.WHITE);setEms(3)}
   row.addView(input)
   row.addView(Button(this).apply{text="OK";setOnClickListener{Schedule.setBreak(this@MainActivity,i,input.text.toString().toIntOrNull()?:5);refreshWidgets()}})
   root.addView(row)
  }
  root.addView(TextView(this).apply{text="Добавь виджет через удержание рабочего стола → Виджеты → School Timer.";setTextColor(Color.LTGRAY);setPadding(0,22,0,0)})
  setContentView(ScrollView(this).apply{addView(root)})
 }
 private fun refreshWidgets(){val m=AppWidgetManager.getInstance(this);val ids=m.getAppWidgetIds(android.content.ComponentName(this,SchoolWidget::class.java));SchoolWidget.onUpdate(this,m,ids)}
}
