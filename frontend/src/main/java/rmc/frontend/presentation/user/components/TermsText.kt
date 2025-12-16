package rmc.frontend.presentation.user.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import rmc.frontend.presentation.framework.components.RmcText

@Composable
fun TermsText() {
    RmcText(
        text = buildAnnotatedString {
            append("By clicking continue, you agree to our ")
            withStyle(SpanStyle(color = Color(0xFFD32F2F))) { append("Terms of Service") }
            append(" and ")
            withStyle(SpanStyle(color = Color(0xFFD32F2F))) { append("Privacy Policy") }
        },
        modifier = Modifier.fillMaxWidth()
    )
}