package com.example.lifecycle

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "ActivityLifecycle"
    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.lifecycleText)
        textView.append("onCreate called\n")
        Log.d(TAG, "onCreate called")
    }

    override fun onStart() {
        super.onStart()
        textView.append("onStart called\n")
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        textView.append("onResume called\n")
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        textView.append("onPause called\n")
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        textView.append("onStop called\n")
        Log.d(TAG, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        textView.append("onDestroy called\n")
        Log.d(TAG, "onDestroy called")
    }

    override fun onRestart() {
        super.onRestart()
        textView.append("onRestart called\n")
        Log.d(TAG, "onRestart called")
    }
}
