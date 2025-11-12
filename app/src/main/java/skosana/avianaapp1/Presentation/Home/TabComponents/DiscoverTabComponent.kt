package skosana.avianaapp1.Presentation.Home.TabComponents

import android.Manifest
import android.Manifest.*
import android.Manifest.permission.*
import skosana.avianaapp1.R
import android.content.Context
import android.content.pm.PackageManager
import android.content.pm.PackageManager.*
import android.os.Build
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.PermissionChecker
import androidx.core.content.PermissionChecker.checkSelfPermission
import androidx.lifecycle.viewModelScope
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import skosana.avianaapp1.Domain.Models.NotableBirdSightings.NotableBirdSightings
import skosana.avianaapp1.Features.Notifications.NotificationService
import skosana.avianaapp1.Presentation.Common.BirdCardComponent
import skosana.avianaapp1.Presentation.Common.NotificationDialog
import skosana.avianaapp1.Presentation.Common.SaveBirdDialog
import skosana.avianaapp1.Presentation.Common.ToastMsg
import skosana.avianaapp1.Presentation.Home.REQUEST_CODE_NOTIFICATION_PERMISSIONS
import skosana.avianaapp1.Presentation.Navigation.BirdViewModel
import skosana.avianaapp1.Presentation.Navigation.MapsViewModel
import skosana.avianaapp1.Presentation.Navigation.SettingsViewModel
import skosana.avianaapp1.Presentation.Settings.Utils.LanguageSettingsUtils
import skosana.avianaapp1.ui.theme.Peach
import skosana.avianaapp1.ui.theme.TextBrown
import skosana.avianaapp1.ui.theme.WhiteNew
import skosana.avianaapp1.ui.theme.WhiteishBg

@RequiresApi(Build.VERSION_CODES.R)
@Composable
fun DiscoverTabComponent(
    mapsViewModel: MapsViewModel,
    birdViewModel: BirdViewModel,
    context: Context,
    settingsViewModel: SettingsViewModel,

) {
    val Name = CoroutineName("DiscoverTabComponent")
    val Scope = CoroutineScope(Name)
    var languageSettings by remember { mutableStateOf("English")}

    val notificationService = NotificationService(LocalContext.current.applicationContext)

    LaunchedEffect(true) {
        birdViewModel.NotableBirdSightings
    }

    LaunchedEffect(true) {
        Scope.launch(Dispatchers.IO) {
            settingsViewModel.birdingLanguage.collect {
                prefsLang -> Log.d("DiscoverTabComponent", "Prefs Language: $prefsLang")
                languageSettings = prefsLang

                Log.i("DiscoverTabComponent", "Language: ${languageSettings}")
                val queryLang = LanguageSettingsUtils.Languagess[languageSettings]
                Log.i("DiscoverTabComponent", "Query Language: $queryLang")
                if (queryLang != null) {
                    birdViewModel.getTaxonomicBirds(queryLang)
                }

            }

        }



    }
    Scaffold {

        Column(
            modifier = Modifier
                .fillMaxSize(1F)
                .background(WhiteishBg)
                .padding(vertical = 6.dp)

        ) {
            Spacer(modifier = Modifier.padding(it))
            Column {
                ShowDefaultBirdsDiscover(viewModel = mapsViewModel, birdViewModel = birdViewModel,notificationService)

            }
}
}

}

@RequiresApi(Build.VERSION_CODES.R)
@Composable
 fun ShowDefaultBirdsDiscover(
    viewModel: MapsViewModel,
    birdViewModel: BirdViewModel,
    notificationService: NotificationService
) {
    val birds = birdViewModel.BirdsDefault.collectAsState()
    birdViewModel.BirdPhotoUrls.collectAsState()
    val context = LocalContext.current


    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        getNotificationPermissions(context)
    }
    LaunchedEffect(true) {
        getNotificationPermissions(context)
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.padding(vertical = 6.dp)
    ) {
        mutableStateOf("")
        //val context = LocalContext.current.applicationContext.applicationContext
        //val context = LocalContext.current.applicationContext as Application
        //val dialogState by remember { mutableStateOf(false) }


        birds.value.take(30).forEachIndexed { index, it ->
            item {
                val dialogState = remember { mutableStateOf(false) }
                val dialogState2 = remember { mutableStateOf(false) }


               /* BirdCardComponent(
                    titleText = it.sciName,
                    subtitleText = it.comName,
                    otherName = it.familyCode,
                    dateText = it.category,
                    onViewButtonClick = { showNotification(notificationService) },
                    onSaveClick = { showNotificationToSave(notificationService) }

                )*/
                BirdCardComponent2(onNotificationClick = {
                   // dialogState.value = true
                    showNotification(notificationService = notificationService)

                }, onSaveClick = {
                    birdViewModel.viewModelScope.launch {
                        birdViewModel.birdService.saveBirdSighting(
                            NotableBirdSightings(
                                comName = it.comName,
                                sciName = it.sciName ,
                                speciesCode = it.speciesCode ,


                            )
                        )
                    }
                })
                if (dialogState.value) {
                    /*SaveBirdDialog(
                        name = it.comName,
                        it.familySciName,
                        onDismiss = { dialogState.value = false })*/
                    NotificationDialog(name = it.comName,it.sciName, onDismiss = { dialogState.value = false })


                }
                if(dialogState2.value) {
                    SaveBirdDialog(
                        name = it.comName ,
                        SciName = it.sciName
                    ) {
                        dialogState2.value = false
                    }
                }
            }
        }
    }
}

private fun showNotification( notificationService: NotificationService) {
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
    //notificationService.showNotification()
}
}

private fun showNotificationToSave( notificationService: NotificationService) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        notificationService.showNotification()
    }
}

@RequiresApi(Build.VERSION_CODES.R)
private fun getNotificationPermissions(context: Context) {
    try {
        // Check if the app already has the permissions.
        val hasAccessNotificationPolicyPermission =
            checkSelfPermission(context, ACCESS_NOTIFICATION_POLICY) != PermissionChecker.PERMISSION_GRANTED
        val hasPostNotificationsPermission =
            checkSelfPermission(context,POST_NOTIFICATIONS) != PermissionChecker.PERMISSION_GRANTED

        // If the app doesn't have the permissions, request them.
        when {
            !hasAccessNotificationPolicyPermission || !hasPostNotificationsPermission -> {
                // Request the permissions.
                ActivityCompat.requestPermissions(
                    context as androidx.fragment.app.FragmentActivity,
                    arrayOf(
                        ACCESS_NOTIFICATION_POLICY,
                        POST_NOTIFICATIONS
                    ),
                    REQUEST_CODE_NOTIFICATION_PERMISSIONS
                )
            }
            else -> {
                // proceed
               // Log.d(TAG, "Notification Permissions : previously granted successfully")
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }

}

@Composable
fun BirdCardComponent2(
    // Content Properties
    imageUrl: String = "",
    title: String = "African Fish Eagle",
    subtitle: String = "Haliaeetus vocifer",
    date: String = "Spotted 2 days ago",

    // State Properties
    isSaved: Boolean = false,
    notificationsEnabled: Boolean = false,

    // Action Callbacks
    onSaveClick: () -> Unit = {},
    onNotificationClick: () -> Unit = {},
    onCardClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onCardClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WhiteNew)
    ) {
        Column {
            // Image Section
            Image(
                painter = rememberAsyncImagePainter(
                    model = R.drawable.avianalogo
                ),
                contentDescription = "Image of $title",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)),
                contentScale = ContentScale.Crop
            )

            // Content Section
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                // Title and Subtitle
                Text(
                    text = title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextBrown,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    fontStyle = FontStyle.Italic,
                    color = TextBrown.copy(alpha = 0.7f),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Date Row
                Row(
                    modifier = Modifier.padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Date",
                        tint = TextBrown.copy(alpha = 0.6f),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.padding(4.dp))
                    Text(
                        text = date,
                        fontSize = 14.sp,
                        color = TextBrown.copy(alpha = 0.8f)
                    )
                }

                // Actions Row
                BirdCardActions(
                    isSaved = isSaved,
                    notificationsEnabled = notificationsEnabled,
                    onSaveClick = onSaveClick,
                    onNotificationClick = onNotificationClick
                )
            }
        }
    }
}

@Composable
fun BirdCardActions(
    isSaved: Boolean,
    notificationsEnabled: Boolean,
    onSaveClick: () -> Unit,
    onNotificationClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Save Action
        IconToggleButton(
            checked = isSaved,
            onCheckedChange = { onSaveClick() },
            modifier = Modifier.size(48.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.Bookmark,
                    contentDescription = if (isSaved) "Remove from saved" else "Save bird",
                    tint = if (isSaved) Peach else TextBrown.copy(alpha = 0.6f),
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = if (isSaved) "Saved" else "Save",
                    fontSize = 10.sp,
                    color = if (isSaved) Peach else TextBrown.copy(alpha = 0.6f)
                )
            }
        }

        // Notification Action
        IconToggleButton(
            checked = notificationsEnabled,
            onCheckedChange = { onNotificationClick() },
            modifier = Modifier.size(48.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = if (notificationsEnabled) Icons.Filled.Notifications else Icons.Outlined.Notifications,
                    contentDescription = if (notificationsEnabled) "Disable notifications" else "Enable notifications",
                    tint = if (notificationsEnabled) Peach else TextBrown.copy(alpha = 0.6f),
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = if (notificationsEnabled) "On" else "Off",
                    fontSize = 10.sp,
                    color = if (notificationsEnabled) Peach else TextBrown.copy(alpha = 0.6f)
                )
            }
        }
    }
}

