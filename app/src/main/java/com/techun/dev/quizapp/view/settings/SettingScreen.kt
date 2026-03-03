package com.techun.dev.quizapp.view.settings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.techun.dev.quizapp.domain.models.AppLanguage
import com.techun.dev.quizapp.domain.models.QuizMode
import com.techun.dev.quizapp.domain.models.QuizModeInfo
import com.techun.dev.quizapp.view.core.components.QuizButton
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.core.components.QuizTopAppBar
import org.koin.compose.viewmodel.koinViewModel

private val Indigo = Color(0xFF6366F1)
private val PracticeGreen = Color(0xFF2E7D32)
private val PracticeGreenBg = Color(0xFFE8F5E9)
private val ExamBlue = Color(0xFF1565C0)
private val ExamBlueBg = Color(0xFFE3F2FD)
private val SpeedOrange = Color(0xFFE65100)
private val SpeedOrangeBg = Color(0xFFFFF3E0)
private val Amber = Color(0xFFF59E0B)
private val AmberDark = Color(0xFFF97316)
private val Emerald = Color(0xFF10B981)
private val BorderGray = Color(0xFFE0E0E0)

private val quizModes = listOf(
    QuizModeInfo(
        QuizMode.PRACTICE,
        Icons.Default.Edit,
        "Práctica",
        "Sin límite de tiempo, con pistas",
        PracticeGreen,
        PracticeGreenBg
    ),
    QuizModeInfo(
        QuizMode.EXAM,
        Icons.Default.Star,
        "Examen",
        "Condiciones reales de evaluación",
        ExamBlue,
        ExamBlueBg
    ),
    QuizModeInfo(
        QuizMode.SPEED,
        Icons.Default.PlayArrow,
        "Velocidad",
        "Contra reloj, máxima adrenalina",
        SpeedOrange,
        SpeedOrangeBg
    ),
)

private val questionOptions = listOf(5, 10, 15, 20, 25, 30)

@Composable
fun SettingScreen(
    onBackClick: () -> Unit, settingViewModel: SettingViewModel = koinViewModel()
) {
    val uiState by settingViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.showSavedFeedback) {
        if (uiState.showSavedFeedback) {
            snackbarHostState.showSnackbar("¡Ajustes guardados!")
            settingViewModel.onFeedbackShown()
        }
    }

    Scaffold(topBar = {
        QuizTopAppBar(onBackClicked = { onBackClick() })
    }, snackbarHost = { SnackbarHost(snackbarHostState) }) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {

                // SECCIONES
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(top = 20.dp, bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    SectionQuizMode(
                        selectedMode = uiState.selectedMode,
                        onModeSelected = settingViewModel::onModeSelected
                    )
                    SectionQuestionCount(
                        selectedCount = uiState.selectedCount,
                        onCountSelected = settingViewModel::onCountSelected
                    )
                    SectionLanguage(
                        selectedLanguage = uiState.selectedLanguage,
                        onLanguageSelected = settingViewModel::onLanguageSelected
                    )
                    SaveButton(settingViewModel::saveSettings)
                }
            }
        }
    }
}

@Composable
private fun SectionQuizMode(
    selectedMode: QuizMode, onModeSelected: (QuizMode) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader("Modalidad del Quiz", Indigo)
        quizModes.forEach { info ->
            QuizModeCard(info, selectedMode == info.mode) { onModeSelected(info.mode) }
        }
    }
}


@Composable
private fun QuizModeCard(
    info: QuizModeInfo, isSelected: Boolean, onClick: () -> Unit
) {
    val surfaceColor = MaterialTheme.colorScheme.surface
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val outlineColor = MaterialTheme.colorScheme.outline

    val bgColor by animateColorAsState(
        if (isSelected) surfaceColor else surfaceVariant, tween(250), label = "bg"
    )
    val borderColor by animateColorAsState(
        if (isSelected) info.activeColor else Color.Transparent, tween(250), label = "bd"
    )
    val iconBg by animateColorAsState(
        if (isSelected) info.activeColor else outlineColor,  // ✅ se adapta al tema
        tween(250), label = "ib"
    )
    val textColor by animateColorAsState(
        if (isSelected) info.activeColor else onSurfaceVariant, // ✅ legible en claro y oscuro
        tween(250), label = "tc"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(bgColor)
            .border(2.dp, borderColor, MaterialTheme.shapes.medium)
            .clickable(
                remember { MutableInteractionSource() }, indication = null, onClick = onClick
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Ícono
        Box(
            Modifier
                .size(42.dp)
                .clip(MaterialTheme.shapes.small)
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                info.icon, null, tint = Color.White, modifier = Modifier.size(22.dp)
            )
        }

        // Textos
        Column(Modifier.weight(1f)) {
            QuizText(
                info.title, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = textColor
            )
            QuizText(
                info.description,
                fontSize = 11.sp,
                color = Color(0xFF999999),
                fontWeight = FontWeight.Medium
            )
        }

        // Radio custom
        Box(
            Modifier
                .size(20.dp)
                .clip(CircleShape)
                .border(2.5.dp, if (isSelected) info.activeColor else BorderGray, CircleShape)
                .background(if (isSelected) info.activeColor else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
    }
}

@Composable
private fun SectionQuestionCount(
    selectedCount: Int, onCountSelected: (Int) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            SectionHeader("Cantidad de Preguntas", Amber)
            Spacer(Modifier.weight(1f))
//
            // Badge número activo
            Box(
                Modifier
                    .clip(MaterialTheme.shapes.medium)
                    .background(Brush.linearGradient(listOf(Amber, AmberDark)))
                    .padding(horizontal = 12.dp, vertical = 2.dp),
                contentAlignment = Alignment.Center
            ) {
                QuizText(
                    "$selectedCount",
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp
                )
            }
        }

        // Grid 3 columnas
        questionOptions.chunked(3).forEach { rowItems ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowItems.forEach { n ->
                    QuestionChip(n, selectedCount == n, { onCountSelected(n) }, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun QuestionChip(
    number: Int, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier
) {
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant

    val scale by animateFloatAsState(
        if (isSelected) 1.05f else 1f, spring(stiffness = Spring.StiffnessMedium), label = "scale"
    )

    Box(
        modifier
            .scale(scale)
            .clip(MaterialTheme.shapes.small)
            .background(
                if (isSelected) Brush.linearGradient(listOf(Amber, AmberDark))
                else Brush.linearGradient(listOf(surfaceVariant, surfaceVariant))
            )
            .clickable(remember { MutableInteractionSource() }, null, onClick = onClick)
            .padding(vertical = 10.dp), contentAlignment = Alignment.Center
    ) {
        QuizText(
            "$number",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp,
            color = if (isSelected) Color.White else onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun SectionLanguage(
    selectedLanguage: AppLanguage, onLanguageSelected: (AppLanguage) -> Unit
) {
    val isSpanish = selectedLanguage == AppLanguage.SPANISH
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(if (isSpanish) "Idioma de la App" else "App Language", Emerald)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            AppLanguage.entries.forEach { lang ->
                LanguageCard(
                    lang,
                    selectedLanguage == lang,
                    { onLanguageSelected(lang) },
                    Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun LanguageCard(
    language: AppLanguage, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier
) {
    val surfaceColor = MaterialTheme.colorScheme.surface
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val tertiary = MaterialTheme.colorScheme.tertiary

    val borderColor by animateColorAsState(
        if (isSelected) Emerald else Color.Transparent, tween(250), label = "b"
    )
    val bgColor by animateColorAsState(
        if (isSelected) surfaceColor else surfaceVariant, // ✅
        tween(250), label = "bg"
    )
    val textColor by animateColorAsState(
        if (isSelected) tertiary else onSurfaceVariant, // ✅
        tween(250), label = "t"
    )

    Row(
        modifier
            .clip(MaterialTheme.shapes.small)
            .background(bgColor)
            .border(2.5.dp, borderColor, MaterialTheme.shapes.small)
            .clickable(remember { MutableInteractionSource() }, null, onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Bandera como texto (emoji o abreviatura)
        QuizText(if (language == AppLanguage.SPANISH) "🇪🇸" else "🇺🇸", fontSize = 24.sp)
        QuizText(
            language.displayName, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = textColor
        )
    }
}

@Composable
private fun SaveButton(onClick: () -> Unit) {
    QuizButton(
        text = "Guardar Ajustes",
        onclick = onClick,
        Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = MaterialTheme.shapes.large
    )
}

@Composable
private fun SectionHeader(title: String, accentColor: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            Modifier
                .width(4.dp)
                .height(18.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(accentColor)
        )
        QuizText(title, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
    }
}