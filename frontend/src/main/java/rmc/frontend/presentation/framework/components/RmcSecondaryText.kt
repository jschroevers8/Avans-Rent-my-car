package rmc.frontend.presentation.framework.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import rmc.frontend.presentation.framework.theme.RmcColors

@Composable
fun RmcSecondaryText(
    text: String,
    fontSize: Int = 13
) {
    Text(
        text = text,
        style = TextStyle(
            color = RmcColors.TextSecondary,
            fontSize = fontSize.sp,
        )
    )
}
