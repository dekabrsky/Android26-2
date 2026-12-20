package ru.urfu.droidpractice1.content

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.urfu.droidpractice1.R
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
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MainActivityScreen()
}
