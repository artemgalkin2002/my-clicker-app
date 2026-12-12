package com.example.clicker

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(30, 100, 220),
                    Color.rgb(30, 210, 190)
                )
            )
        }

        val counter = TextView(this).apply {
            text = "0"
            textSize = 48f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "НАЖМИ МЕНЯ"
            textSize = 20f
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.RED)
                cornerRadius = 30f
            }
        }

        button.setOnClickListener {
            count++
            counter.text = count.toString()
        }

        layout.addView(counter)
        layout.addView(button)

        setContentView(layout)
    }
}
