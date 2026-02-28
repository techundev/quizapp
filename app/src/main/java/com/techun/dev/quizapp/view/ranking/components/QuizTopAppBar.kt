package com.techun.dev.starwarapp.detailscreen.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.techun.dev.starwarapp.R
import com.techun.dev.starwarapp.core.components.WikiHeaderLogo
import com.techun.dev.starwarapp.core.components.WikiText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WikiTopAppBar(
    onBackClicked: () -> Unit,
    onSearchClicked: () -> Unit,
    onShareClicked: () -> Unit,
    title: String? = null,
    backgroundColor: Color = Color.Transparent
) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = onBackClicked) {
                Icon(
                    painter = painterResource(R.drawable.arrow_back),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }, title = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = title
                ) { currentTitle ->
                    if (currentTitle == null) {
                        WikiHeaderLogo(modifier = Modifier.padding(start = 50.dp))
                    } else {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            WikiText(
                                text = currentTitle,
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge,
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .padding(start = 8.dp)
                            )
                        }
                    }
                }
            }
        }, actions = {
            IconButton(onClick = onSearchClicked) {
                Icon(
                    painter = painterResource(R.drawable.search),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            IconButton(onClick = onShareClicked) {
                Icon(
                    painter = painterResource(R.drawable.share),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = backgroundColor
        )
    )
}