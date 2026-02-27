package com.techun.dev.quizapp.view.about

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.BuildConfig
import com.techun.dev.quizapp.core.components.QuizAsyncImage
import com.techun.dev.quizapp.core.components.QuizText

@Preview(showBackground = true)
@Composable
fun AboutScreen() {
    Scaffold { paddingValues ->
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
                    .size(150.dp)
                    .clip(CircleShape)
                    .border(4.dp, MaterialTheme.colorScheme.primary, CircleShape),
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
                        text = "Stack Tecnológico",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    TechnologyItem(label = "Lenguaje", tech = "Kotlin 2.0")
                    TechnologyItem("UI", "Jetpack Compose (Material 3)")
                    TechnologyItem("Arquitectura", "MVVM + Clean Architecture")
                    TechnologyItem("Persistencia", "Room Database")
                    TechnologyItem("Asincronía", "Coroutines & Flow")
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            QuizText(
                text = "Este proyecto forma parte de la Carrera Técnica en Desarrollo Android, diseñada para enseñar gestión de estados, timers y persistencia de datos.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.weight(1f))

            QuizText(
                text = "Versión $appVersion",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline
            )
        }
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