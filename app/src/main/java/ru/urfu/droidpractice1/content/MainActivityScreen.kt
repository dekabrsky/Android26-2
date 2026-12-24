@file:OptIn(ExperimentalMaterial3Api::class)

package ru.urfu.droidpractice1.content

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import ru.urfu.droidpractice1.R
import ru.urfu.droidpractice1.SecondActivity
import ru.urfu.droidpractice1.ui.theme.DroidPractice1Theme

@Composable
fun MainActivityScreen() {
    var likes by rememberSaveable { mutableIntStateOf(0) }
    var dislikes by rememberSaveable { mutableIntStateOf(0) }
    var secondRead by rememberSaveable { mutableStateOf(false) }

    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            secondRead = result.data?.getBooleanExtra(SecondActivity.EXTRA_READ, false) ?: false
        }
    }

    val title = stringResource(R.string.first_title)
    val body = stringResource(R.string.first_body)

    DroidPractice1Theme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.article_title)) },
                    actions = {
                        IconButton(onClick = {
                            val send = Intent(Intent.ACTION_SEND)
                                .setType("text/plain")
                                .putExtra(Intent.EXTRA_TEXT, "$title\n\n$body")
                            context.startActivity(Intent.createChooser(send, null))
                        }) { Icon(Icons.Default.Share, contentDescription = "Поделиться") }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(title, style = MaterialTheme.typography.headlineMedium)
                Text(
                    stringResource(R.string.first_lead),
                    style = MaterialTheme.typography.titleMedium,
                    fontStyle = FontStyle.Italic
                )
                AsyncImage(
                    model = "https://picsum.photos/seed/sleep/800/450",
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                )
                Text(body, style = MaterialTheme.typography.bodyLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = { likes++ }) { Text("👍 $likes") }
                    OutlinedButton(onClick = { dislikes++ }) { Text("👎 $dislikes") }
                }
                Button(
                    onClick = {
                        launcher.launch(
                            Intent(context, SecondActivity::class.java)
                                .putExtra(SecondActivity.EXTRA_READ, secondRead)
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val next = stringResource(R.string.second_title)
                    Text(if (secondRead) "✓ Прочитано: $next" else "Читать дальше: $next")
                }
            }
        }
    }
}
