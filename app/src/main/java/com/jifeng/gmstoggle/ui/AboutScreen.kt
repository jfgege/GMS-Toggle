package com.jifeng.gmstoggle.ui

import android.content.Context
import android.content.Intent
import android.graphics.Typeface
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jifeng.gmstoggle.R
import com.jifeng.gmstoggle.ui.theme.GmsToggleTheme

private const val GITHUB_URL = "https://github.com/jfgege/GMS-Toggle"

private val CondensedMedium = FontFamily(
    Typeface.create("sans-serif-condensed-medium", Typeface.NORMAL)
)

@Composable
fun AboutScreen() {
    val context = LocalContext.current

    AboutContent(onOpenGithub = { openGithub(context) })
}

@Composable
private fun AboutContent(onOpenGithub: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.mipmap.ic_launcher_foreground),
            contentDescription = stringResource(R.string.app_name),
            modifier = Modifier
                .padding(top = 32.dp)
                .size(90.dp)
        )

        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )

        Text(
            text = stringResource(R.string.about_version),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )

        Text(
            text = stringResource(R.string.about_description),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onOpenGithub),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.github),
                contentDescription = stringResource(R.string.github),
                modifier = Modifier
                    .padding(top = 24.dp)
                    .size(32.dp)
            )

            Text(
                text = stringResource(R.string.github),
                fontFamily = CondensedMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 24.dp)
            )
        }
    }
}

private fun openGithub(context: Context) {
    if (GITHUB_URL.isEmpty()) {
        Toast.makeText(context, "未配置", Toast.LENGTH_SHORT).show()
        return
    }
    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(GITHUB_URL)))
}

@Preview(showBackground = true)
@Composable
private fun AboutScreenPreview() {
    GmsToggleTheme {
        AboutContent(onOpenGithub = {})
    }
}
