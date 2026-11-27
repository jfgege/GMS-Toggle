package com.jifeng.gmstoggle.ui

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import com.jifeng.gmstoggle.GmsController
import com.jifeng.gmstoggle.R
import com.jifeng.gmstoggle.ui.theme.GmsToggleTheme

private val GMS_SETTINGS = ComponentName(
    GmsController.SECURITY_CENTER_PACKAGE,
    GmsController.GMS_SETTINGS_ACTIVITY
)

@Composable
fun HomeScreen() {
    val context = LocalContext.current
    var installed by remember { mutableStateOf(GmsController.isInstalled(context)) }
    var enabled by remember { mutableStateOf(GmsController.isEnabled(context)) }

    LifecycleResumeEffect(Unit) {
        installed = GmsController.isInstalled(context)
        enabled = GmsController.isEnabled(context)
        onPauseOrDispose { }
    }

    HomeContent(
        installed = installed,
        enabled = enabled,
        onOpenSettings = { openGmsSettings(context) }
    )
}

@Composable
private fun HomeContent(
    installed: Boolean,
    enabled: Boolean,
    onOpenSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        Card(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.play_services1),
                    contentDescription = stringResource(R.string.gmsservices),
                    modifier = Modifier.height(30.dp)
                )

                Text(
                    text = if (!installed) {
                        "Google Play 服务未安装"
                    } else {
                        "Google Play 服务" + (if (enabled) "已启用" else "未启用")
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 15.dp)
                )
            }
        }

        FilledTonalButton(
            onClick = onOpenSettings,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .height(60.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_gms),
                contentDescription = null,
                modifier = Modifier.size(30.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(stringResource(R.string.open_gms_settings))
        }
    }
}

private fun openGmsSettings(context: Context) {
    val intent = Intent().apply {
        component = GMS_SETTINGS
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }
    try {
        context.startActivity(intent)
    } catch (e: Throwable) {
        try {
            context.startActivity(Intent(Settings.ACTION_SETTINGS))
            Toast.makeText(context, "无法直接打开 GMS 页面，已打开系统设置", Toast.LENGTH_LONG).show()
        } catch (ignored: Throwable) {
            Toast.makeText(context, "无法打开 GMS 设置页面：${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenEnabledPreview() {
    GmsToggleTheme {
        HomeContent(installed = true, enabled = true, onOpenSettings = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenDisabledPreview() {
    GmsToggleTheme {
        HomeContent(installed = true, enabled = false, onOpenSettings = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenNotInstalledPreview() {
    GmsToggleTheme {
        HomeContent(installed = false, enabled = false, onOpenSettings = {})
    }
}
