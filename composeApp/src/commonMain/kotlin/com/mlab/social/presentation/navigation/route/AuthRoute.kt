package com.mlab.social.presentation.navigation.route

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.mlab.social.presentation.AuthViewModel
import com.mlab.social.presentation.MainViewModel
import com.mlab.social.presentation.base.Info
import com.mlab.social.presentation.navigation.Screens
import com.mlab.social.presentation.navigation.components.entryWithVM
import com.mlab.social.presentation.navigation.components.replaceWith
import com.mlab.social.presentation.screens.auth.AuthScreen
import com.mlab.social.presentation.screens.auth.ForgottenPassword
import com.mlab.social.presentation.screens.auth.SignInScreen
import com.mlab.social.presentation.screens.auth.SignUpScreen
import com.mlab.social.presentation.screens.auth.VerifyOtpScreen

fun EntryProviderScope<NavKey>.authRoute(
    mainViewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    entryWithVM<Screens.Auth, AuthViewModel>(mainViewModel.backStack) {
        AuthScreen(
            onSignIn = {
                mainViewModel.backStack.add(Screens.SignIn)
            },
            onSignUp = {
                mainViewModel.backStack.add(Screens.SignUp)
            },
            onGoogleSignIn = {

            },
            onFacebookSignIn = {

            }
        )
    }
    entryWithVM<Screens.SignIn, AuthViewModel>(mainViewModel.backStack) {
        val error by viewModel.errorFlow.collectAsStateWithLifecycle(Info())
        val userPreviousEmail = viewModel.localSettings.userEmail
        LaunchedEffect(Unit) {
            viewModel.successFlow.collect {
                if (it.type == Info.Type.SuccessSignIn) {
                    mainViewModel.backStack.replaceWith(Screens.Home)
                    viewModel.clearSuccess()
                }
            }
        }
        SignInScreen(
            userPreviousEmail = userPreviousEmail,
            error = error,
            onSignIn = { email, pass, rememberMe ->
                viewModel.signIn(email, pass, rememberMe)
            },
            onSignUp = {
                mainViewModel.backStack.add(Screens.SignUp)
            },
            onGoogleSignIn = {

            },
            onFacebookSignIn = {

            },
            onForgotPassword = {
                mainViewModel.backStack.add(Screens.ForgotPassword)
            },
            onBack = mainViewModel.backStack::removeLastOrNull,
            onClearError = {
                viewModel.clearError()
            },
            modifier = modifier
        )
    }
    entryWithVM<Screens.SignUp, AuthViewModel>(mainViewModel.backStack) {
        SignUpScreen(
            onSignUp = { email, pass, rePass ->
                mainViewModel.backStack.replaceWith(Screens.Home)
            },
            onGoogleSignIn = {

            },
            onFacebookSignIn = {

            },
            onBack = mainViewModel.backStack::removeLastOrNull,
            modifier = modifier
        )
    }
    entryWithVM<Screens.ForgotPassword, AuthViewModel>(mainViewModel.backStack) {
        ForgottenPassword(
            onSendOTP = {
                mainViewModel.backStack.add(Screens.VerifyOtp)
            },
            onBack = mainViewModel.backStack::removeLastOrNull,
            modifier = modifier
        )
    }
    entryWithVM<Screens.VerifyOtp, AuthViewModel>(mainViewModel.backStack) {
        VerifyOtpScreen(
            onConfirmClick = {
                mainViewModel.backStack.replaceWith(Screens.Home)
            },
            onResendOtp = {
//                viewModel.resendOtp()
            },
            onBack = mainViewModel.backStack::removeLastOrNull,
            modifier = modifier
        )
    }
}