package ru.urfu.droidpractice1.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.urfu.droidpractice1.R
import ru.urfu.droidpractice1.ui.theme.DroidPractice1Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainActivityScreen(
    secondArticleRead: Boolean,
    onShare: () -> Unit,
    onOpenSecondArticle: () -> Unit
) {
    var rating by rememberSaveable { mutableIntStateOf(0) }

    DroidPractice1Theme {
        val typography = MaterialTheme.typography
        val colors = MaterialTheme.colorScheme

        Scaffold(
            topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = stringResource(R.string.history_title),
                    style = typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.history_intro),
                    style = typography.titleMedium
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    AsyncImage(
                        model = stringResource(R.string.eniac_url),
                        placeholder = painterResource(R.drawable.eniac),
                        error = painterResource(R.drawable.eniac),
                        contentDescription = stringResource(R.string.eniac_description),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(196.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Text(
                        text = stringResource(R.string.eniac_credit),
                        style = typography.bodySmall,
                        color = colors.onSurfaceVariant
                    )
                }
                Text(
                    text = stringResource(R.string.history_section_title),
                    style = typography.titleLarge
                )
                Text(
                    text = stringResource(R.string.history_rules),
                    style = typography.bodyLarge
                )
                Text(
                    text = stringResource(R.string.history_learning),
                    style = typography.bodyMedium,
                    fontStyle = FontStyle.Italic
                )
                HorizontalDivider()
                Text(
                    text = stringResource(R.string.article_rating, rating.coerceAtLeast(0)),
                    style = typography.titleMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { rating = rating.coerceAtLeast(0) + 1 },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(R.string.like))
                    }
                    OutlinedButton(
                        onClick = { if (rating > 0) rating-- },
                        modifier = Modifier.weight(1f),
                        enabled = rating > 0
                    ) {
                        Text(stringResource(R.string.dislike))
                    }
                }
                OutlinedButton(onClick = onShare, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.share_article))
                }
                HorizontalDivider()
                Text(
                    text = stringResource(
                        if (secondArticleRead) R.string.second_read else R.string.second_unread
                    ),
                    style = typography.bodyMedium
                )
                Button(onClick = onOpenSecondArticle, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.open_second_article))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainScreenPreview() {
    MainActivityScreen(secondArticleRead = false, onShare = {}, onOpenSecondArticle = {})
}
