package com.mlab.social

import androidx.compose.runtime.Composable
import com.mlab.social.di.appModules
import com.mlab.social.presentation.navigation.SetupNavDisplay
import com.mlab.social.ui.theme.SocialTheme
import com.mlab.social.utils.log
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.koin.compose.KoinMultiplatformApplication
import org.koin.dsl.KoinConfiguration

@Composable
fun App() {
    if(BuildKonfig.IS_DEBUG)
        Napier.base(DebugAntilog())
    getPlatform().log()
    KoinMultiplatformApplication(config = KoinConfiguration { modules(appModules) }) {
        SocialTheme {
            SetupNavDisplay()
        }
    }
}