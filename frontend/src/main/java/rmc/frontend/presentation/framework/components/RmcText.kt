package rmc.frontend.presentation.framework.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import rmc.frontend.presentation.framework.theme.RmcColors

@Composable
fun RmcText(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Center
) {
    Text(
        text = text,
        modifier = modifier,
        style = TextStyle(
            color = RmcColors.TextPrimary,
            fontSize = 15.sp,
            lineHeight = 16.sp,
            textAlign = textAlign
        )
    )
}
