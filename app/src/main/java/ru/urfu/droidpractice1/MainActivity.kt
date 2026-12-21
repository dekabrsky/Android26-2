package ru.urfu.droidpractice1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import ru.urfu.droidpractice1.content.MainActivityScreen

class MainActivity : ComponentActivity() {
    private var secondArticleRead by mutableStateOf(false)

    private val openSecondArticle =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                secondArticleRead = result.data?.getBooleanExtra(SecondActivity.EXTRA_READ, false)
                    ?: false
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MainActivity", "onCreate")
        secondArticleRead = savedInstanceState?.getBoolean(SecondActivity.EXTRA_READ) ?: false

        setContent {
            MainActivityScreen(
                secondArticleRead = secondArticleRead,
                onShare = ::shareArticle,
                onOpenSecondArticle = {
                    val intent = Intent(this, SecondActivity::class.java)
                        .putExtra(SecondActivity.EXTRA_READ, secondArticleRead)
                    openSecondArticle.launch(intent)
                }
            )
        }
    }

    private fun shareArticle() {
        val text = listOf(
            R.string.history_title,
            R.string.history_intro,
            R.string.history_section_title,
            R.string.history_rules,
            R.string.history_learning
        ).joinToString("\n\n") { getString(it) }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        startActivity(Intent.createChooser(intent, getString(R.string.share_article)))
    }

    override fun onStart() {
        super.onStart()
        Log.d("MainActivity", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MainActivity", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MainActivity", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MainActivity", "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("MainActivity", "onRestart")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(SecondActivity.EXTRA_READ, secondArticleRead)
        Log.d("MainActivity", "onSaveInstanceState")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MainActivity", "onDestroy")
    }
}
