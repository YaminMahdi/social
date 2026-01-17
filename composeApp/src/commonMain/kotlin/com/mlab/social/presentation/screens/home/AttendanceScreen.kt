package com.mlab.social.presentation.screens.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.mlab.social.domain.model.enums.SocialType
import com.mlab.social.domain.model.ui.ActionItem
import com.mlab.social.presentation.components.ActionCard
import com.mlab.social.ui.theme.Dimen

@Composable
fun SocialScreen(
    modifier: Modifier = Modifier,
    isConnected: Boolean,
    onMarkSocial: (SocialType) -> Unit,
    onSyncSocial: (SocialType) -> Unit,
    bottomPadding: Dp
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(Dimen.Standard)
    ) {
        Text(
            text = "General Social",
            style = MaterialTheme.typography.titleSmall,
            color = Color(0xFF4CAF50),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimen.Medium)
                .padding(Dimen.responsiveHorizontalPadding())
        )
        ActionCard(
            actionItem = ActionItem(
                title = "Mark Social",
                subtitle = "Mark as present\nor absent",
                status = "Ready to mark",
                statusColor = Color(0xFF4CAF50),
                icon = Icons.Rounded.Person,
                iconBackgroundColor = Color(0xFF4CAF50),
                onClick = {
                    onMarkSocial(SocialType.General)
                }
            )
        )
        Spacer(modifier = Modifier.height(Dimen.Standard))
        ActionCard(
            actionItem = ActionItem(
                title = "Sync Social",
                subtitle = "Mark as present\nor absent",
                status = if (isConnected) "Ready to sync" else "Server offline",
                statusColor = Color(0xFF4CAF50),
                icon = Icons.Rounded.Upload,
                iconBackgroundColor = if (isConnected) Color(0xFF4CAF50) else Color.Gray,
                onClick = {
                    onSyncSocial(SocialType.General)
                }
            )
        )

        HorizontalDivider(
            modifier = Modifier
                .padding(Dimen.StandardPlus)
                .padding(Dimen.responsiveHorizontalPadding())
        )

        Text(
            text = "Training Social",
            style = MaterialTheme.typography.titleSmall,
            color = Color(0xFF2196F3),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = Dimen.Medium)
                .padding(Dimen.responsiveHorizontalPadding())
        )

        ActionCard(
            actionItem = ActionItem(
                title = "Mark Social",
                subtitle = "Mark as present\nor absent",
                status = "Ready to mark",
                statusColor = Color(0xFF2196F3),
                icon = Icons.Rounded.Person,
                iconBackgroundColor = Color(0xFF2196F3),
                onClick = {
                    onMarkSocial(SocialType.Training)
                }
            )
        )
        Spacer(modifier = Modifier.height(Dimen.Standard))
        ActionCard(
            actionItem = ActionItem(
                title = "Sync Social",
                subtitle = "Mark as present\nor absent",
                status = if (isConnected) "Ready to sync" else "Server offline",
                statusColor = Color(0xFF2196F3),
                icon = Icons.Rounded.Upload,
                iconBackgroundColor = if (isConnected) Color(0xFF2196F3) else Color.Gray,
                onClick = {
                    onSyncSocial(SocialType.Training)
                }
            )
        )

        Spacer(modifier = Modifier.height(bottomPadding))
    }
}