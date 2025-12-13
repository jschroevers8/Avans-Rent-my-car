package rmc.frontend.presentation.notification

import NotificationItem
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.presentation.general.BottomNavigationBar
import rmc.frontend.presentation.general.components.NotificationCard

@Composable
fun NotificationScreen(backStack: NavBackStack<NavKey>) {

    // Hardcoded notifications
    val notifications = listOf(
        NotificationItem(
            title = "New favorite",
            message = "Someone added your car to favorites.",
            time = "2 min ago"
        ),
        NotificationItem(
            title = "New order",
            message = "Your car has been booked successfully.",
            time = "1 hour ago"
        ),
        NotificationItem(
            title = "Reminder",
            message = "Your rental ends tomorrow.",
            time = "Yesterday"
        )
    )

    Scaffold(
        bottomBar = {
            BottomNavigationBar(backStack = backStack) { screen ->
                backStack.add(screen)
            }
        },
        containerColor = Color(0xFF1F1F1F)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1F1F1F))
                .padding(padding)
        ) {
            Spacer(Modifier.height(20.dp))

            Text(
                text = "Notifications",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                items(notifications) { notification ->
                    NotificationCard(notification)
                }
            }
        }
    }
}
