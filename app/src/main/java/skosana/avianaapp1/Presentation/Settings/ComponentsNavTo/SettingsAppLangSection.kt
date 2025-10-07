package skosana.avianaapp1.Presentation.Settings.ComponentsNavTo

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import skosana.avianaapp1.Presentation.Navigation.SettingsViewModel
import skosana.avianaapp1.Presentation.Settings.constants.AppLanguage
import skosana.avianaapp1.ui.theme.Brown
import skosana.avianaapp1.ui.theme.DarkPurpleBackGround
import skosana.avianaapp1.ui.theme.Peach
import skosana.avianaapp1.ui.theme.TextBrown
import skosana.avianaapp1.ui.theme.WhiteNew
import skosana.avianaapp1.ui.theme.WhiteishBg

@Composable
fun AppLanguageSettings(
    context: Context,
    NavBackClick: () -> Unit  ,
    settingsViewModel: SettingsViewModel
) {

    val currentLanguage by settingsViewModel.currentLanguage.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(WhiteishBg)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(WhiteishBg)
        ) {
            // Header with Back Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkPurpleBackGround)
                    .padding(vertical = 20.dp, horizontal = 16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = NavBackClick,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Peach
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = settingsViewModel.getString("select_language"),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Peach
                    )
                }
            }

            // Current Language Indicator
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),


                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = settingsViewModel.getString("current_language"),
                        color = TextBrown,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = currentLanguage.displayName,
                        color = Peach,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        text = when (currentLanguage) {
                            is AppLanguage.English -> "The app will display in English"
                            is AppLanguage.Afrikaans -> "Die app sal in Afrikaans vertoon word"
                            is AppLanguage.IsiXhosa -> "I-app iza kubonakala ngesiXhosa"
                            else -> {
                                ""
                            }
                        },
                        color = TextBrown.copy(alpha = 0.7f),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            // Language Options
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                items(AppLanguage.allLanguages) { language ->
                    LanguageOptionCard(
                        language = language,
                        isSelected = currentLanguage == language,
                        onLanguageSelected = {
                            settingsViewModel.setLanguage(language)
                            //onLanguageSelected()
                        },
                        settingsViewModel = settingsViewModel
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                }
            }
        }
    }
}

@Composable
fun LanguageOptionCard(
    language: AppLanguage,
    isSelected: Boolean,
    onLanguageSelected: () -> Unit,
    settingsViewModel: SettingsViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onLanguageSelected() },

        shape = RoundedCornerShape(12.dp),
        border = if (isSelected) BorderStroke(2.dp, Peach) else null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = language.displayName,
                    color = TextBrown,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.padding(4.dp))

                // Language description
                Text(
                    text = when (language) {
                        is AppLanguage.English -> "Global language - most widely used"
                        is AppLanguage.Afrikaans -> "Suid-Afrikaanse taal - South African language"
                        is AppLanguage.IsiXhosa -> "Ulwimi lwaseMzantsi Afrika - South African language"
                    },
                    color = TextBrown.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.padding(4.dp))

                // Sample text in the language
                Text(
                    text = when (language) {
                        is AppLanguage.English -> "Welcome to Bird Watcher"
                        is AppLanguage.Afrikaans -> "Welkom by Voëlkyker"
                        is AppLanguage.IsiXhosa -> "Wamkelekile kwi-Bird Watcher"
                    },
                    color = TextBrown.copy(alpha = 0.8f),
                    fontSize = 12.sp,
                    fontStyle = FontStyle.Italic
                )
            }

            // Selection Indicator
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(
                        color = if (isSelected) Peach else Color.Transparent,
                        shape = CircleShape
                    )
                    .border(
                        width = 2.dp,
                        color = if (isSelected) Brown else TextBrown.copy(alpha = 0.3f),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selected",
                        tint = WhiteishBg,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}