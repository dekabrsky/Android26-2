package ru.urfu.droidpractice1

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity

open class LoggingActivity : ComponentActivity() {
    private fun log(event: String) = Log.d("Lifecycle", "${javaClass.simpleName}: $event").let { }

    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); log("onCreate") }
    override fun onStart() { super.onStart(); log("onStart") }
    override fun onResume() { super.onResume(); log("onResume") }
    override fun onPause() { log("onPause"); super.onPause() }
    override fun onStop() { log("onStop"); super.onStop() }
    override fun onRestart() { super.onRestart(); log("onRestart") }
    override fun onDestroy() { log("onDestroy"); super.onDestroy() }
}
