@file:OptIn(ExperimentalMaterial3Api::class)

package ru.urfu.droidpractice1.content

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.urfu.droidpractice1.R
import ru.urfu.droidpractice1.ui.theme.DroidPractice1Theme

@Composable
fun MainActivityScreen(
    isSecondArticleRead: Boolean = false,
    onShareClick: (String) -> Unit = {},
    onNextArticleClick: () -> Unit = {}
) {
    var likesCount by rememberSaveable { mutableIntStateOf(0) }
    var dislikesCount by rememberSaveable { mutableIntStateOf(0) }

    val heading = stringResource(id = R.string.first_article_heading)
    val subtitle = stringResource(id = R.string.first_article_subtitle)
    val intro = stringResource(id = R.string.first_article_intro)
    val sectionTitle = stringResource(id = R.string.first_article_section_title)
    val body = stringResource(id = R.string.first_article_body)
    val quote = stringResource(id = R.string.first_article_quote)

    val shareText = "$heading\n\n$subtitle\n\n$intro\n\n$body"

    DroidPractice1Theme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text(text = stringResource(id = R.string.article_title)) },
                    actions = {
                        IconButton(onClick = { onShareClick(shareText) }) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = stringResource(id = R.string.btn_share)
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                ArticleContent(
                    heading = heading,
                    subtitle = subtitle,
                    imageUrl = stringResource(id = R.string.tea_ceremony_image_url),
                    intro = intro,
                    sectionTitle = sectionTitle,
                    body = body,
                    quote = quote
                )

                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(12.dp))

                RatingSection(
                    likesCount = likesCount,
                    dislikesCount = dislikesCount,
                    onLikeClick = { likesCount++ },
                    onDislikeClick = { dislikesCount++ }
                )

                Spacer(modifier = Modifier.height(24.dp))

                NextArticleCard(
                    isRead = isSecondArticleRead,
                    onClick = onNextArticleClick
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ArticleContent(
    heading: String,
    subtitle: String,
    imageUrl: String,
    intro: String,
    sectionTitle: String,
    body: String,
    quote: String
) {
    Text(
        text = heading,
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = subtitle,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Spacer(modifier = Modifier.height(16.dp))

    AsyncImage(
        model = imageUrl,
        contentDescription = "Чайная церемония",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxWidth()
            .height(210.dp)
            .clip(RoundedCornerShape(12.dp))
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = intro,
        style = MaterialTheme.typography.bodyLarge
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = sectionTitle,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
        text = body,
        style = MaterialTheme.typography.bodyMedium
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = quote,
        style = MaterialTheme.typography.bodyLarge,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
    )
}

@Composable
private fun RatingSection(
    likesCount: Int,
    dislikesCount: Int,
    onLikeClick: () -> Unit,
    onDislikeClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedButton(onClick = onLikeClick) {
            Icon(
                imageVector = Icons.Default.ThumbUp,
                contentDescription = "Лайк",
                modifier = Modifier.padding(end = 6.dp)
            )
            Text(text = likesCount.toString())
        }

        OutlinedButton(
            onClick = onDislikeClick,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Icon(
                imageVector = Icons.Default.ThumbUp,
                contentDescription = "Дизлайк",
                modifier = Modifier
                    .padding(end = 6.dp)
                    .rotate(180f)
            )
            Text(text = dislikesCount.toString())
        }
    }
}

@Composable
private fun NextArticleCard(
    isRead: Boolean,
    onClick: () -> Unit
) {
    val linkText = if (isRead) {
        stringResource(id = R.string.link_next_article_read)
    } else {
        stringResource(id = R.string.link_next_article)
    }
    val linkColor = if (isRead) Color(0xFF9E9E9E) else Color(0xFF333333)

    Card(
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(1.dp, Color(0xFFBDBDBD)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFEEEEEE)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
    ) {
        Text(
            text = linkText,
            style = MaterialTheme.typography.bodyLarge,
            color = linkColor,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainActivityScreen()
}