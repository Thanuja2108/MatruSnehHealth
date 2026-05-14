package com.mindmatrix.matrusneh

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.mindmatrix.matrusneh.navigation.MatruSnehNavGraph
import com.mindmatrix.matrusneh.ui.theme.MatruSnehTheme
import com.mindmatrix.matrusneh.ui.viewmodel.MatruSnehViewModelFactory
import com.mindmatrix.matrusneh.ui.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {
    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestNotificationPermission()

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel(
                factory = MatruSnehViewModelFactory(application),
            )
            val settings by settingsViewModel.settings.collectAsStateWithLifecycle()
            val navController = rememberNavController()

            MatruSnehTheme(darkTheme = settings.darkMode) {
                MatruSnehNavGraph(
                    navController = navController,
                    application = application,
                )
            }
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.POST_NOTIFICATIONS,
        ) == PackageManager.PERMISSION_GRANTED
        if (!granted) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}
