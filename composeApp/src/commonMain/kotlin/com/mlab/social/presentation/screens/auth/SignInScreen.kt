package com.mlab.social.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.mlab.social.presentation.components.ButtonText
import com.mlab.social.presentation.components.LabelText
import com.mlab.social.ui.theme.Dimen
import com.mlab.social.ui.theme.SocialTheme
import com.mlab.social.utils.bounceOnClick
import com.mlab.social.utils.singleClick
import com.mlab.social.presentation.base.Info
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen(
    userPreviousEmail: String = "",
    error: Info = Info(),
    onSignIn: (email: String, pass: String, rememberMe: Boolean) -> Unit = { _, _, _ -> },
    onSignUp: () -> Unit = {},
    onGoogleSignIn: () -> Unit = {},
    onFacebookSignIn: () -> Unit = {},
    onForgotPassword: () -> Unit = {},
    onBack: () -> Unit = {},
    onClearError: () -> Unit = {},
    modifier: Modifier = Modifier.fillMaxSize()
) {
    val focusManager = LocalFocusManager.current
    val emailState = rememberTextFieldState(userPreviousEmail)
    val passState = rememberTextFieldState()
    var showPassword by rememberSaveable { mutableStateOf(false) }
    var rememberMe by rememberSaveable { mutableStateOf(false) }


    // Clear errors when text changes
    LaunchedEffect(emailState.text) {
        if (error.type == Info.Type.InvalidEmail) onClearError()
    }

    LaunchedEffect(passState.text) {
        if (error.type == Info.Type.InvalidPassword) onClearError()
    }

    Column(modifier = modifier) {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
            ),
            title = { Text("Sign In") },
            navigationIcon = {
                IconButton(onClick = singleClick(onBack)) {
                    Icon(Icons.Rounded.ArrowBackIosNew, contentDescription = "Back")
                }
            },
            windowInsets = WindowInsets(),
            modifier = Modifier.padding(bottom = Dimen.StandardPlus)
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = Dimen.Standard)
        ) {
            OutlinedTextField(
                state = emailState,
                labelPosition = TextFieldLabelPosition.Above(),
                label = {
                    LabelText("Email")
                },
                placeholder = {
                    Text("Enter your email")
                },
                isError = error.type == Info.Type.InvalidEmail,
                supportingText = {
                    Text(
                        text = if (error.message.isBlank() || error.type != Info.Type.InvalidEmail) "" else error.message,
                        color = MaterialTheme.colorScheme.error
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Medium)
                    .semantics { contentType = ContentType.EmailAddress },
                shape = MaterialTheme.shapes.large,
                lineLimits = TextFieldLineLimits.SingleLine,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )
            OutlinedSecureTextField(
                state = passState,
                labelPosition = TextFieldLabelPosition.Above(),
                label = {
                    LabelText("Password")
                },
                placeholder = {
                    Text("Enter your password")
                },
                isError = error.type == Info.Type.InvalidPassword,
                supportingText = {
                    Text(
                        text = if (error.message.isBlank() || error.type != Info.Type.InvalidPassword) "" else error.message,
                        color = MaterialTheme.colorScheme.error
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Medium)
                    .semantics { contentType = ContentType.Password },
                shape = MaterialTheme.shapes.large,
                textObfuscationMode = if (showPassword) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped,
                trailingIcon = {
                    IconButton(onClick = { showPassword = !showPassword }) {
                        Icon(
                            imageVector = if (showPassword) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                            contentDescription = null,
                            tint = if (showPassword) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        )
                    }
                },
                onKeyboardAction = { performDefaultAction ->
                    focusManager.clearFocus()
                    onSignIn(emailState.text.toString(), passState.text.toString(), rememberMe)
                    performDefaultAction()
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Go
                )
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Standard)
            ) {
                Checkbox(
                    checked = rememberMe,
                    onCheckedChange = {
                        rememberMe = it
                    },
                    modifier = Modifier
                        .scale(.8f)
                        .bounceOnClick()
                        .offset(x = -Dimen.MediumPlus)

                )
                Text(
                    text = "Remember me",
                    modifier = Modifier
                        .offset(x = -Dimen.Standard)
                )
                Spacer(modifier = Modifier.weight(1f))
                TextButton(
                    onClick = singleClick(onForgotPassword),
                    modifier = Modifier
                        .bounceOnClick()
                        .offset(x = Dimen.Small)
                ) {
                    Text(
                        text = "Forgot Password?",
                        color = MaterialTheme.colorScheme.outline
                    )
                }
            }

            Button(
                onClick = singleClick {
                    focusManager.clearFocus()
                    onSignIn(
                        emailState.text.toString(),
                        passState.text.toString(),
                        rememberMe
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Medium)
                    .bounceOnClick()
            ) {
                ButtonText(text = "Sign In")
            }


            SocialAuth(
                onGoogleSignIn = onGoogleSignIn,
                onFacebookSignIn = onFacebookSignIn,
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Don't have an account?",
                    color = MaterialTheme.colorScheme.outline
                )
                TextButton(
                    onClick = singleClick(onSignUp),
                    modifier = Modifier.bounceOnClick()
                ) {
                    Text(text = "Sign Up")
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
private fun SignInScreenPre() {
    SocialTheme {
        SignInScreen(modifier = Modifier.fillMaxSize().background(Color.White))
    }
}