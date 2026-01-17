package com.mlab.social.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.serialization.saved
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.mlab.social.data.local.LocalSettings
import com.mlab.social.presentation.base.BaseViewModel
import com.mlab.social.presentation.navigation.Screens
import com.mlab.social.presentation.navigation.navConfiguration

class MainViewModel(
    val settings: LocalSettings,
    savedStateHandle: SavedStateHandle
) : BaseViewModel() {
    val isUserLoggedIn
        get() = settings.isUserLoggedIn

    val backStack by savedStateHandle.saved(
        configuration = navConfiguration
    ) {
        NavBackStack(if (isUserLoggedIn) Screens.Home else Screens.Auth)
    }

    fun logout(backStack: NavBackStack<NavKey>) {
        launch(loading = Loading.Gone) {
            settings.token = null
            val oldBackStack = backStack.toList()
            backStack.add(Screens.Auth)
            backStack.removeAll(oldBackStack)
        }
    }

    fun updateSelectedDate(selectedDate: Long) {
//        this.selectedDate.value = selectedDate
    }
}