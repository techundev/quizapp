package com.techun.dev.quizapp.view.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.techun.dev.quizapp.R
import com.techun.dev.quizapp.domain.models.AppLanguage
import com.techun.dev.quizapp.domain.models.QuizMode
import com.techun.dev.quizapp.domain.models.QuizModeInfo
import com.techun.dev.quizapp.view.core.components.QuizButton
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.core.components.QuizTopAppBar
import com.techun.dev.quizapp.view.settings.components.LanguageCard
import com.techun.dev.quizapp.view.settings.components.QuestionChip
import com.techun.dev.quizapp.view.settings.components.QuizModeCard
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingScreen(
    onBackClick: () -> Unit, settingViewModel: SettingViewModel = koinViewModel()
) {
    val uiState by settingViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val settingsSaved = stringResource(R.string.settings_screen_settings_saved)
    val quizModes = listOf(
        QuizModeInfo(
            QuizMode.PRACTICE,
            Icons.Default.Edit,
            stringResource(R.string.settings_screen_relaxed_title),
            stringResource(R.string.settings_screen_relaxed_desc),
            PracticeGreen,
            PracticeGreenBg
        ),
        QuizModeInfo(
            QuizMode.EXAM,
            Icons.Default.Star,
            stringResource(R.string.settings_screen_normal_title),
            stringResource(R.string.settings_screen_normal_desc),
            ExamBlue,
            ExamBlueBg
        ),
        QuizModeInfo(
            QuizMode.SPEED,
            Icons.Default.PlayArrow,
            stringResource(R.string.settings_screen_speed_title),
            stringResource(R.string.settings_screen_speed_desc),
            SpeedOrange,
            SpeedOrangeBg
        ),
    )
    LaunchedEffect(uiState.showSavedFeedback) {
        if (uiState.showSavedFeedback) {
            snackbarHostState.showSnackbar(settingsSaved)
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

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .padding(top = 20.dp, bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    SectionQuizMode(
                        quizModes = quizModes,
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
    selectedMode: QuizMode, onModeSelected: (QuizMode) -> Unit, quizModes: List<QuizModeInfo>
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(stringResource(R.string.settings_screen_title_quiz_mode), Indigo)
        quizModes.forEach { info ->
            QuizModeCard(info, selectedMode == info.mode) { onModeSelected(info.mode) }
        }
    }
}

@Composable
private fun SectionQuestionCount(
    selectedCount: Int, onCountSelected: (Int) -> Unit
) {
    val questionOptions = listOf(5, 10, 15, 20, 25, 30)

    Column(
        Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            SectionHeader(stringResource(R.string.settings_screen_title_quistion_count), Amber)
            Spacer(Modifier.weight(1f))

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
private fun SectionLanguage(
    selectedLanguage: AppLanguage, onLanguageSelected: (AppLanguage) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(stringResource(R.string.settings_screen_title_app_language), Emerald)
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
private fun SaveButton(onClick: () -> Unit) {
    QuizButton(
        text = stringResource(R.string.settings_screen_save_settings),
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