package ru.urfu.droidpractice1.content

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.urfu.droidpractice1.R
import ru.urfu.droidpractice1.SecondActivity
import ru.urfu.droidpractice1.ui.theme.DroidPractice1Theme

@Composable
fun MainActivityScreen() {
    DroidPractice1Theme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MarsArticle()
            }
        }
    }
}

@Composable
private fun MarsArticle() {
    val context = LocalContext.current
    val type = MaterialTheme.typography
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = stringResource(R.string.mars_category),
            style = type.labelLarge,
            color = colors.primary
        )
        Text(
            text = stringResource(R.string.mars_title),
            style = type.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(stringResource(R.string.mars_intro), style = type.titleMedium)
        Image(
            painter = painterResource(R.drawable.mars),
            contentDescription = stringResource(R.string.mars_image),
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(Color.Black, RoundedCornerShape(16.dp))
                .padding(16.dp)
        )
        Text(
            text = stringResource(R.string.mars_credit),
            style = type.bodySmall,
            color = colors.onSurfaceVariant
        )
        Text(stringResource(R.string.mars_dust_title), style = type.titleLarge)
        Text(stringResource(R.string.mars_dust), style = type.bodyLarge)
        Text(stringResource(R.string.mars_sunset), style = type.bodyLarge)
        Text(stringResource(R.string.mars_time_title), style = type.titleLarge)
        Text(stringResource(R.string.mars_time), style = type.bodyLarge)
        ArticleRating()
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val article = listOf(
                    R.string.mars_title,
                    R.string.mars_intro,
                    R.string.mars_dust_title,
                    R.string.mars_dust,
                    R.string.mars_sunset,
                    R.string.mars_time_title,
                    R.string.mars_time
                ).joinToString("\n\n") { context.getString(it) }

                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                    this.type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, article)
                }
                context.startActivity(Intent.createChooser(sendIntent, null))
            }
        ) {
            Text(stringResource(R.string.share_article))
        }
        JupiterLink()
    }
}

@Composable
private fun JupiterLink() {
    val context = LocalContext.current
    var isRead by rememberSaveable { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            isRead = result.data?.getBooleanExtra(SecondActivity.EXTRA_READ, isRead) ?: isRead
        }
    }

    OutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            val intent = Intent(context, SecondActivity::class.java)
                .putExtra(SecondActivity.EXTRA_READ, isRead)
            launcher.launch(intent)
        }
    ) {
        Text(stringResource(if (isRead) R.string.jupiter_read else R.string.read_jupiter))
    }
}

private enum class Rating { NONE, LIKE, DISLIKE }

@Composable
private fun ArticleRating() {
    var rating by rememberSaveable { mutableStateOf(Rating.NONE) }
    val liked = rating == Rating.LIKE
    val disliked = rating == Rating.DISLIKE

    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        FilterChip(
            selected = liked,
            onClick = { rating = if (liked) Rating.NONE else Rating.LIKE },
            label = { Text(stringResource(R.string.likes, if (liked) 1 else 0)) }
        )
        FilterChip(
            selected = disliked,
            onClick = { rating = if (disliked) Rating.NONE else Rating.DISLIKE },
            label = { Text(stringResource(R.string.dislikes, if (disliked) 1 else 0)) }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainActivityScreen()
}
