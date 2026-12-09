package com.suyziss.emptyapp

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.View

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK
        window.decorView.systemUiVisibility = 0

        setContentView(View(this).apply {
            setBackgroundColor(Color.BLACK)
            isFocusable = false
        })
    }
}
