package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LifecycleEventObserver
import ru.urfu.droidpractice1.content.MainActivityScreen

class MainActivity : ComponentActivity() {
    private var likes by mutableStateOf(0)
    private var dislikes by mutableStateOf(0)
    private var isRead by mutableStateOf(false)

    private val secondArticle = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            isRead = result.data?.getBooleanExtra(SecondActivity.READ, isRead) ?: isRead
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(LifecycleEventObserver { _, event ->
            Log.d("MainActivity", event.name)
        })

        likes = savedInstanceState?.getInt("likes") ?: 0
        dislikes = savedInstanceState?.getInt("dislikes") ?: 0
        isRead = savedInstanceState?.getBoolean("read") ?: false

        setContent {
            MainActivityScreen(
                likes = likes,
                dislikes = dislikes,
                isRead = isRead,
                onLike = { likes++ },
                onDislike = { dislikes++ },
                onShare = ::shareArticle,
                onOpenArticle = ::openSecondArticle
            )
        }
    }

    private fun shareArticle() {
        val text = listOf(
            getString(R.string.first_title),
            getString(R.string.first_intro),
            getString(R.string.first_body)
        ).joinToString("\n\n")
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        startActivity(Intent.createChooser(intent, getString(R.string.share)))
    }

    private fun openSecondArticle() {
        val intent = Intent(this, SecondActivity::class.java)
        intent.putExtra(SecondActivity.READ, isRead)
        secondArticle.launch(intent)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("likes", likes)
        outState.putInt("dislikes", dislikes)
        outState.putBoolean("read", isRead)
        super.onSaveInstanceState(outState)
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("MainActivity", "ON_RESTART")
    }
}
