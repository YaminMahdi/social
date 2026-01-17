package com.mlab.social.presentation.screens.auth

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.content.MediaType
import androidx.compose.foundation.content.ReceiveContentListener
import androidx.compose.foundation.content.contentReceiver
import androidx.compose.foundation.content.hasMediaType
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.placeCursorAtEnd
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mlab.social.Platform
import com.mlab.social.getPlatform
import com.mlab.social.getText
import com.mlab.social.presentation.components.ButtonText
import com.mlab.social.ui.theme.Dimen
import com.mlab.social.ui.theme.SocialTheme
import com.mlab.social.utils.bounceOnClick
import com.mlab.social.utils.log
import com.mlab.social.utils.singleClick
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerifyOtpScreen(
    onBack: () -> Unit = {},
    onConfirmClick: (String) -> Unit = {},
    onResendOtp: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val otpState = rememberTextFieldState()
    var timeLeft by rememberSaveable { mutableStateOf(57) }
    var isResendEnabled by rememberSaveable { mutableStateOf(false) }

    // Countdown timer
    LaunchedEffect(timeLeft) {
        if (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        } else {
            isResendEnabled = true
        }
    }

    // Reset timer when resend is clicked
    fun handleResendClick() {
        if (isResendEnabled) {
            timeLeft = 60
            isResendEnabled = false
            onResendOtp()
        }
    }

    Column(modifier = modifier) {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
            ),
            title = { Text("Verify OTP") },
            navigationIcon = {
                IconButton(onClick = singleClick(onBack)) {
                    Icon(Icons.Rounded.ArrowBackIosNew, contentDescription = "Back")
                }
            },
            windowInsets = WindowInsets(),
            modifier = Modifier.padding(bottom = Dimen.StandardPlus)
        )

        Column(
            modifier = Modifier
                .padding(horizontal = Dimen.Standard),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Enter your OTP which has been sent to your email and completely verify your account.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // OTP Input Fields
            OtpInputField(
                otpState = otpState,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Resend OTP Section
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                Text(
                    text = "A code has been sent to your phone",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }

            if (!isResendEnabled) {
                Text(
                    text = "Resend in 00:${timeLeft.toString().padStart(2, '0')}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(bottom = 32.dp)
                )
            } else {
                TextButton(
                    onClick = ::handleResendClick,
                    modifier = Modifier.padding(bottom = 32.dp)
                ) {
                    Text(
                        text = "Resend OTP",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Button(
                onClick = singleClick {
                    focusManager.clearFocus()
                    onConfirmClick(otpState.text.toString())
                },
                enabled = otpState.text.length == 6,
                modifier = Modifier
                    .fillMaxWidth()
                    .bounceOnClick(),
                shape = RoundedCornerShape(25.dp)
            ) {
                ButtonText(text = "Confirm")
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OtpInputField(
    otpState: TextFieldState,
    modifier: Modifier = Modifier,
    otpCount: Int = 6,
) {
    val focusRequester = remember { FocusRequester() }
    val coroutineScope = rememberCoroutineScope()
    val clipboard = LocalClipboard.current
    val receiveContentListener = remember {
        ReceiveContentListener { transferableContent ->
            if (transferableContent.hasMediaType(MediaType.Text)) {
                coroutineScope.launch {
                    val digits =
                        transferableContent.clipEntry.getText().orEmpty().filter { it.isDigit() }.take(otpCount)
                    if (digits.isNotEmpty())
                        otpState.setTextAndPlaceCursorAtEnd(digits)
                }
            }
            transferableContent
        }
    }


    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
        clipboard.getClipEntry()?.getText().log("clipboard")
    }

    BasicTextField(
        state = otpState,
        modifier = modifier
            .focusRequester(focusRequester)
            .apply {
                if (getPlatform() == Platform.Android)
                    contentReceiver(receiveContentListener)
            }
        ,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        inputTransformation = {
            val currentText = asCharSequence().toString()
            val filteredText = currentText.filter { it.isDigit() }.take(otpCount)

            if (currentText != filteredText) {
                replace(0, currentText.length, filteredText)
                placeCursorAtEnd()
            }
        },
        decorator = { innerTextField ->
            SelectionContainer {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(otpCount) { index ->
                        val char = when {
                            index >= otpState.text.length -> ""
                            else -> otpState.text[index].toString()
                        }
                        val isFocused = otpState.text.length == index
                        CharView(
                            text = char,
                            isFocused = isFocused
                        )
                    }
                }
            }

            // Hide the actual text field
            Box(modifier = Modifier.height(1.dp).alpha(0f)) {
                innerTextField()
            }
        }
    )
}

@Composable
private fun CharView(
    text: String,
    isFocused: Boolean,
) {
    val borderColor = when {
        isFocused -> MaterialTheme.colorScheme.primary
        text.isNotEmpty() -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
    }

    val backgroundColor = when {
        text.isNotEmpty() -> MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
        else -> MaterialTheme.colorScheme.surface
    }

    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .border(
                width = 2.dp,
                color = borderColor,
                shape = RoundedCornerShape(8.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            ),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Preview
@Composable
private fun VerifyOtpScreenPre() {
    SocialTheme {
        VerifyOtpScreen(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        )
    }
}