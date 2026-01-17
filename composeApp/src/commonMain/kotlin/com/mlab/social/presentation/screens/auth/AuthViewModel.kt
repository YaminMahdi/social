package com.mlab.social.presentation.screens.auth

import com.mlab.social.data.local.LocalSettings
import com.mlab.social.domain.repo.AuthRepo
import com.mlab.social.presentation.base.BaseViewModel
import com.mlab.social.presentation.base.Info
import com.mlab.social.utils.isValidEmail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

class AuthViewModel(
    private val authRepo: AuthRepo,
    val localSettings: LocalSettings
) : BaseViewModel(){

    fun signIn(email: String, pass: String, rememberMe: Boolean) {
        launch(Dispatchers.IO) {
            delay(1.seconds)
            if (!email.isValidEmail())
                errorFlow.emit(Info("Invalid Email", Info.Type.InvalidEmail))
            else if (pass.isBlank())
                errorFlow.emit(Info("Invalid Password", Info.Type.InvalidPassword))
            else {
                localSettings.token = "temp"
                if (rememberMe)
                    localSettings.userEmail = email
                successFlow.emit(Info("Success", Info.Type.SuccessSignIn))
            }
        }
    }
}