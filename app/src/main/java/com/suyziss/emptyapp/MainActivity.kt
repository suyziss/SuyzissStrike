package com.suyziss.emptyapp

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.Window

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            Window.FEATURE_NO_TITLE,
            Window.FEATURE_NO_TITLE
        )
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK
        window.decorView.systemUiVisibility = 0
        window.setBackgroundDrawableResource(android.R.color.black)
        setContentView(View(this).apply {
            setBackgroundColor(Color.BLACK)
            isFocusable = false
        })
    }
}
