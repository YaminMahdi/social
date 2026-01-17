package com.mlab.social.presentation.navigation

import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule

@Serializable
object Screens{
    @Serializable data object Auth : NavKey
    @Serializable object SignIn : NavKey
    @Serializable object SignUp : NavKey
    @Serializable object ForgotPassword : NavKey
    @Serializable object VerifyOtp : NavKey

    @Serializable data object Home : NavKey

    @Serializable data object QrScanner : NavKey

    @Serializable
    object Dialog {
        @Serializable data class DatePicker(val date: Long) : NavKey
        @Serializable data class Error(
            val body: String,
            val title: String = "Warning"
        ) : NavKey
        @Serializable data class Confirmation(
            val isConfirmRed: Boolean = false,
            val message: String,
            val title: String = "Confirmation",
            val confirmText: String = "Confirm",
            val cancelText: String = "Cancel",
            val action : ConfirmAction,
        ) : NavKey
    }
}

enum class ConfirmAction {
    Logout,
    Exit,
}

// Create a SerializersModule to define polymorphism
val navKeySerializersModule = SerializersModule {
    polymorphic(NavKey::class, Screens.Auth::class, Screens.Auth.serializer())
    polymorphic(NavKey::class, Screens.SignIn::class, Screens.SignIn.serializer())
    polymorphic(NavKey::class, Screens.SignUp::class, Screens.SignUp.serializer())
    polymorphic(NavKey::class, Screens.ForgotPassword::class, Screens.ForgotPassword.serializer())
    polymorphic(NavKey::class, Screens.VerifyOtp::class, Screens.VerifyOtp.serializer())
    polymorphic(NavKey::class, Screens.Home::class, Screens.Home.serializer())
    polymorphic(NavKey::class, Screens.QrScanner::class, Screens.QrScanner.serializer())
    polymorphic(NavKey::class, Screens.Dialog.DatePicker::class, Screens.Dialog.DatePicker.serializer())
    polymorphic(NavKey::class, Screens.Dialog.Error::class, Screens.Dialog.Error.serializer())
    polymorphic(NavKey::class, Screens.Dialog.Confirmation::class, Screens.Dialog.Confirmation.serializer())
}

val navConfiguration = SavedStateConfiguration {
    serializersModule = navKeySerializersModule
}
