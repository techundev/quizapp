package com.techun.dev.quizapp.view.settings

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techun.dev.quizapp.domain.models.AppLanguage
import com.techun.dev.quizapp.domain.models.QuizMode
import com.techun.dev.quizapp.domain.models.QuizModeInfo
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.core.components.QuizTopAppBar
import kotlinx.coroutines.delay

private val DarkNavy = Color(0xFF1A1A2E)
private val MidNavy = Color(0xFF16213E)
private val Indigo = Color(0xFF6366F1)
private val Violet = Color(0xFF8B5CF6)
private val PracticeGreen = Color(0xFF2E7D32)
private val PracticeGreenBg = Color(0xFFE8F5E9)
private val ExamBlue = Color(0xFF1565C0)
private val ExamBlueBg = Color(0xFFE3F2FD)
private val SpeedOrange = Color(0xFFE65100)
private val SpeedOrangeBg = Color(0xFFFFF3E0)
private val Amber = Color(0xFFF59E0B)
private val AmberDark = Color(0xFFF97316)
private val Emerald = Color(0xFF10B981)
private val EmeraldDark = Color(0xFF059669)
private val SurfaceGray = Color(0xFFF8F9FA)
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

@Preview(showBackground = true)
@Composable
fun SettingScreen(
    /* onBackClick: () -> Unit*/
) {
    Scaffold(
        topBar = {
            QuizTopAppBar(onBackClicked = { /*onBackClick()*/ })
        }) { paddingValues ->


        var selectedMode by remember { mutableStateOf(QuizMode.PRACTICE) }
        var selectedCount by remember { mutableStateOf(10) }
        var selectedLanguage by remember { mutableStateOf(AppLanguage.SPANISH) }
        var showSaved by remember { mutableStateOf(false) }

        LaunchedEffect(showSaved) {
            if (showSaved) {
                delay(2000); showSaved = false
            }
        }

        val isSpanish = selectedLanguage == AppLanguage.SPANISH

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
                    SectionQuizMode(selectedMode) { selectedMode = it }
//                    SectionQuestionCount(selectedCount, isSpanish) { selectedCount = it }
//                    SectionLanguage(selectedLanguage) { selectedLanguage = it }
//                    SaveButton(isSpanish) {
//                        onSaveClick(selectedMode, selectedCount, selectedLanguage)
//                        showSaved = true
//                    }
                }
            }
        }
    }
}

@Composable
private fun SectionQuizMode(
    selectedMode: QuizMode,
    onModeSelected: (QuizMode) -> Unit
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
    val bgColor by animateColorAsState(
        if (isSelected) info.backgroundColor else SurfaceGray,
        tween(250),
        label = "bg"
    )
    val borderColor by animateColorAsState(
        if (isSelected) info.activeColor else Color.Transparent,
        tween(250),
        label = "bd"
    )
    val iconBg by animateColorAsState(
        if (isSelected) info.activeColor else BorderGray,
        tween(250),
        label = "ib"
    )
    val textColor by animateColorAsState(
        if (isSelected) info.activeColor else Color(0xFF888888),
        tween(250),
        label = "tc"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(
                remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Ícono
        Box(
            Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) { Icon(info.icon, null, tint = Color.White, modifier = Modifier.size(22.dp)) }

        // Textos
        Column(Modifier.weight(1f)) {
            QuizText(
                info.title,
                fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = textColor
            )
            QuizText(
                info.description,
                fontSize = 11.sp, color = Color(0xFF999999), fontWeight = FontWeight.Medium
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
            if (isSelected) Box(Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(Color.White))
        }
    }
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
        QuizText(title, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = DarkNavy)
    }
}