
package com.apkbuilder.generated

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)
        layout.setBackgroundColor(Color.rgb(15, 23, 42))

        val title = TextView(this)
        title.text = "APK Builder"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val appName = EditText(this)
        appName.hint = "Enter app name"
        appName.setTextColor(Color.WHITE)
        appName.setHintTextColor(Color.LTGRAY)

        val button = Button(this)
        button.text = "Create Project"

        val result = TextView(this)
        result.setTextColor(Color.WHITE)
        result.textSize = 16f

        button.setOnClickListener {
            val name = appName.text.toString().trim()

            result.text = if (name.isEmpty()) {
                "Please enter an app name"
            } else {
                "Project created: $name"
            }
        }

        layout.addView(title)
        layout.addView(appName)
        layout.addView(button)
        layout.addView(result)

        setContentView(layout)
    }
}
