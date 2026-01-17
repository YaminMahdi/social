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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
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
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    onSignUp: (email: String, pass: String, rePass: String) -> Unit = { _, _, _ -> },
    onGoogleSignIn: () -> Unit = {},
    onFacebookSignIn: () -> Unit = {},
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier.fillMaxSize(),
) {
    val focusManager = LocalFocusManager.current
    val emailState = rememberTextFieldState()
    val passState = rememberTextFieldState()
    val rePassState = rememberTextFieldState()
    var showPassword by rememberSaveable { mutableStateOf(false) }
    var showRePassword by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier) {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
            ),
            title = { Text("Sign Up") },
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
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Medium),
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
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Next
                )
            )

            OutlinedSecureTextField(
                state = rePassState,
                labelPosition = TextFieldLabelPosition.Above(),
                label = {
                    LabelText("Confirm Password")
                },
                placeholder = {
                    Text("Enter your password")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Medium),
                shape = MaterialTheme.shapes.large,
                textObfuscationMode = if (showRePassword) TextObfuscationMode.Visible else TextObfuscationMode.RevealLastTyped,
                trailingIcon = {
                    IconButton(onClick = { showRePassword = !showRePassword }) {
                        Icon(
                            imageVector = if (showRePassword) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                            contentDescription = null,
                            tint = if (showRePassword) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        )
                    }
                },
                onKeyboardAction = { performDefaultAction ->
                    focusManager.clearFocus()
                    onSignUp(
                        emailState.text.toString(),
                        passState.text.toString(),
                        rePassState.text.toString()
                    )
                    performDefaultAction()
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Go
                )
            )

            Spacer(modifier = Modifier.size(Dimen.Large))

            Button(
                onClick = singleClick {
                    focusManager.clearFocus()
                    onSignUp(
                        emailState.text.toString(),
                        passState.text.toString(),
                        rePassState.text.toString()
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Dimen.Medium)
                    .bounceOnClick()
            ) {
                ButtonText(text = "Sign Up")
            }


            SocialAuth(
                onGoogleSignIn = onGoogleSignIn,
                onFacebookSignIn = onFacebookSignIn,
                modifier = Modifier.padding(bottom = Dimen.Huge)
            )
        }
    }

}

@Preview
@Composable
private fun SignUpScreenPrev() {
    SocialTheme {
        SignUpScreen(modifier = Modifier.fillMaxSize().background(Color.White))
    }
}