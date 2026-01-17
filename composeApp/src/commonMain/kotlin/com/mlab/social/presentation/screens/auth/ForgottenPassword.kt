package com.mlab.social.presentation.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun ForgottenPassword(
    onBack: () -> Unit = {},
    onSendOTP: (String) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val emailState = rememberTextFieldState()

    Column(modifier = modifier) {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
            ),
            title = { Text("Forgot Password") },
            navigationIcon = {
                IconButton(onClick = singleClick(onBack)) {
                    Icon(Icons.Rounded.ArrowBackIosNew, contentDescription = "Back")
                }
            },
            windowInsets = WindowInsets(),
            modifier = Modifier.padding(bottom = Dimen.StandardPlus)
        )

        Column(
            modifier = Modifier.padding(horizontal = Dimen.Standard)
        ) {
            Text(
                text = "Enter the email associated with your account",
                modifier = Modifier.padding(bottom = Dimen.StandardPlus)
            )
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

            Button(
                onClick = singleClick {
                    focusManager.clearFocus()
                    onSendOTP(emailState.text.toString())
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = Dimen.Medium)
                    .bounceOnClick()
            ) {
                ButtonText(text = "Send OTP")
            }
        }
    }
}

@Preview()
@Composable
private fun ForgottenPasswordPre() {
    SocialTheme {
        ForgottenPassword(modifier = Modifier.fillMaxSize().background(Color.White))
    }
}