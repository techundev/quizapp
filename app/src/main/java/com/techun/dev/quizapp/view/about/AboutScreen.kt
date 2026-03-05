package com.techun.dev.quizapp.view.about

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.techun.dev.quizapp.BuildConfig
import com.techun.dev.quizapp.R
import com.techun.dev.quizapp.view.core.components.QuizAsyncImage
import com.techun.dev.quizapp.view.core.components.QuizCenterAlignedTopAppBar
import com.techun.dev.quizapp.view.core.components.QuizText

@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            QuizCenterAlignedTopAppBar(
                title = stringResource(R.string.home_screen_action_about).uppercase(),
                onBackClicked = { onBackClick() })
        }) { paddingValues ->
        val appVersion = BuildConfig.VERSION_NAME
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1f))
            QuizAsyncImage(
                data = "https://avatars.githubusercontent.com/u/36089409?v=4",
                modifier = Modifier
                    .size(120.dp)
                    .shadow(
                        elevation = 15.dp,
                        shape = CircleShape,
                        clip = false,
                        ambientColor = MaterialTheme.colorScheme.primary,
                        spotColor = MaterialTheme.colorScheme.primary
                    )
                    .clip(CircleShape)
                    .border(3.dp, MaterialTheme.colorScheme.primary, CircleShape),
                contentScale = ContentScale.Crop,
                contentDescription = "Logo"
            )
            Spacer(modifier = Modifier.height(16.dp))
            QuizText(
                text = "Techun.dev",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            QuizText(
                text = "Android Engineer & Mentor",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(32.dp))
            Card(
                modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ), elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    QuizText(
                        text = stringResource(R.string.about_screen_title_stack),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    TechnologyItem(
                        label = stringResource(R.string.about_screen_language_title),
                        tech = "Kotlin 2.0"
                    )
                    TechnologyItem(
                        label = stringResource(R.string.about_screen_title_ui),
                        tech = "Jetpack Compose (Material 3)"
                    )
                    TechnologyItem(
                        label = stringResource(R.string.about_screen_title_architecture),
                        tech = "MVVM + Clean Architecture"
                    )
                    TechnologyItem(
                        label = stringResource(R.string.about_screen_title_pesistance),
                        tech = "Room Database"
                    )
                    TechnologyItem(
                        label = stringResource(R.string.about_screen_title_async),
                        tech = "Coroutines & Flow"
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            QuizText(
                text = stringResource(R.string.about_screen_description_project),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SocialMediaIcon(
                    icon = painterResource(id = R.drawable.linkedin_logo),
                    onClick = { openUrl(context, "https://www.linkedin.com/in/asantosdev/") })
                Spacer(modifier = Modifier.width(20.dp))
                SocialMediaIcon(
                    icon = painterResource(id = R.drawable.github_logo),
                    onClick = { openUrl(context, "https://github.com/TechUn-GT") })
                Spacer(modifier = Modifier.width(20.dp))
                SocialMediaIcon(
                    icon = painterResource(id = R.drawable.fan_page_logo),
                    onClick = { openUrl(context, "https://github.com/TechUn-GT") })
            }
            Spacer(modifier = Modifier.weight(1f))
            QuizText(
                text = stringResource(R.string.about_screen_version, appVersion),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

fun openUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    context.startActivity(intent)
}

@Composable
fun SocialMediaIcon(icon: Painter, onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(48.dp)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), CircleShape)
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun TechnologyItem(label: String, tech: String) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically
    ) {
        QuizText(
            text = "$label: ",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        QuizText(
            text = tech,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}