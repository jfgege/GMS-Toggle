package com.jifeng.gmstoggle.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.jifeng.gmstoggle.R

private enum class Destination(
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int
) {
    Home(R.string.nav_home, R.drawable.ic_home),
    Tile(R.string.nav_tile, R.drawable.ic_tile),
    About(R.string.nav_about, R.drawable.ic_about)
}

@Composable
fun GmsToggleApp() {
    var current by rememberSaveable { mutableStateOf(Destination.Home) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Destination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = current == destination,
                        onClick = { current = destination },
                        icon = {
                            Icon(
                                painter = painterResource(destination.iconRes),
                                contentDescription = stringResource(destination.labelRes)
                            )
                        },
                        label = { Text(stringResource(destination.labelRes)) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (current) {
                Destination.Home -> HomeScreen()
                Destination.Tile -> TileScreen()
                Destination.About -> AboutScreen()
            }
        }
    }
}
