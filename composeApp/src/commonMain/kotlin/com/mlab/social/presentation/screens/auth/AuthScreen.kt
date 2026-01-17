package com.mlab.social.presentation.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mlab.social.presentation.components.ButtonText
import com.mlab.social.ui.theme.Dimen
import com.mlab.social.ui.theme.SocialTheme
import com.mlab.social.utils.bounceOnClick
import com.mlab.social.utils.singleClick
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import social.composeapp.generated.resources.Res
import social.composeapp.generated.resources.app_name
import social.composeapp.generated.resources.ic_facebook
import social.composeapp.generated.resources.ic_google
import social.composeapp.generated.resources.logo

@Composable
fun AuthScreen(
    onSignIn: () -> Unit = {},
    onSignUp: () -> Unit = {},
    onGoogleSignIn: () -> Unit = {},
    onFacebookSignIn: () -> Unit = {},
    modifier: Modifier = Modifier.fillMaxSize()
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(Dimen.Standard)
    ) {
        Image(
            painter = painterResource(Res.drawable.logo),
            contentDescription = null,
            modifier = Modifier.padding(Dimen.Standard)
                .size(100.dp)
                .bounceOnClick()
        )
        Text(
            text = stringResource(Res.string.app_name),
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = Dimen.ExtraLarge)
        )

        Button(
            onClick = singleClick(onSignIn),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimen.MediumPlus)
                .bounceOnClick()
        ) {
            ButtonText(text = "Sign In")
        }

        OutlinedButton(
            onClick = singleClick(onSignUp),
            modifier = Modifier
                .fillMaxWidth()
                .bounceOnClick(),
            colors = ButtonDefaults.outlinedButtonColors()
                .copy(contentColor = MaterialTheme.colorScheme.primary),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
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

@Composable
fun SocialAuth(
    onGoogleSignIn: () -> Unit = {},
    onFacebookSignIn: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(vertical = Dimen.Large)
        ) {
            HorizontalDivider(modifier = Modifier.weight(.45f).padding(horizontal = Dimen.Medium))
            Text(
                text = "Or",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outlineVariant,
            )
            HorizontalDivider(modifier = Modifier.weight(.45f).padding(horizontal = Dimen.Medium))
        }

        OutlinedButton(
            onClick = singleClick(onGoogleSignIn),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimen.MediumPlus)
                .bounceOnClick(),
            colors = ButtonDefaults.outlinedButtonColors()
                .copy(contentColor = MaterialTheme.colorScheme.onPrimaryContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Image(
                painter = painterResource(Res.drawable.ic_google),
                contentDescription = null,
                modifier = Modifier
                    .padding(end = ButtonDefaults.IconSpacing)
                    .size(ButtonDefaults.IconSize)
            )
            ButtonText(text = "Continue with Google")
        }

        OutlinedButton(
            onClick = singleClick(onFacebookSignIn),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimen.Medium)
                .bounceOnClick(),
            colors = ButtonDefaults.outlinedButtonColors()
                .copy(contentColor = MaterialTheme.colorScheme.onPrimaryContainer),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Image(
                painter = painterResource(Res.drawable.ic_facebook),
                contentDescription = null,
                modifier = Modifier
                    .padding(end = ButtonDefaults.IconSpacing)
                    .size(ButtonDefaults.IconSize)
            )
            ButtonText(text = "Continue with Facebook")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AuthScreenPre() {
    SocialTheme {
        AuthScreen(modifier = Modifier.fillMaxSize().background(Color.White))
    }
}