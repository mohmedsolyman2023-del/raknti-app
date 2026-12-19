package com.raknti.app

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity: Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
 super.onCreate(savedInstanceState)
 val text = TextView(this)
 text.text = "ركنتي\n\nأهلاً بيك في ركنتي"
 text.textSize = 28f
 text.gravity = Gravity.CENTER
 setContentView(text)
 }
}
