package com.pmschemes.presentation

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.pmschemes.domain.repository.PreferencesRepository
import com.pmschemes.presentation.navigation.PMSchemesNavHost
import com.pmschemes.presentation.navigation.Screen
import com.pmschemes.presentation.ui.theme.PMSchemesTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    @Inject lateinit var preferencesRepository: PreferencesRepository
    @Inject lateinit var analyticsManager: com.pmschemes.analytics.AnalyticsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val prefs by preferencesRepository.getUserPreferences()
                .collectAsStateWithLifecycle(initialValue = null)

            PMSchemesTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    if (prefs != null) {
                        val start = if (prefs!!.onboardingCompleted) Screen.Home.route else Screen.Disclaimer.route
                        PMSchemesNavHost(rememberNavController(), analyticsManager, start)
                    }
                }
            }
        }
    }
}
