package ru.urfu.droidpractice1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import ru.urfu.droidpractice1.content.MainActivityScreen

class MainActivity : ComponentActivity() {

    private var isSecondArticleRead by mutableStateOf(false)

    private val secondArticleLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            isSecondArticleRead = result.data?.getBooleanExtra(EXTRA_IS_READ, false) ?: false
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (savedInstanceState != null) {
            isSecondArticleRead = savedInstanceState.getBoolean(KEY_IS_READ, false)
        }

        setContent {
            MainActivityScreen(
                isSecondArticleRead = isSecondArticleRead,
                onShareClick = { articleText -> shareArticle(articleText) },
                onNextArticleClick = { openSecondArticle() }
            )
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_IS_READ, isSecondArticleRead)
    }

    private fun shareArticle(text: String) {
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        val shareIntent = Intent.createChooser(sendIntent, getString(R.string.btn_share))
        startActivity(shareIntent)
    }

    private fun openSecondArticle() {
        val intent = Intent(this, SecondActivity::class.java).apply {
            putExtra(EXTRA_IS_READ, isSecondArticleRead)
        }
        secondArticleLauncher.launch(intent)
    }

    companion object {
        const val EXTRA_IS_READ = "extra_is_read"
        private const val KEY_IS_READ = "key_is_read"
    }
}