package rmc.frontend.presentation.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.*
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.R

@Composable
fun LoginScreen(
    backStack: NavBackStack<NavKey>,
    previousScreen: NavKey?,
    viewModel: LoginViewModel = viewModel()
) {
    val state = viewModel.uiState

    viewModel.onLoginSuccess = {
        if (previousScreen != null) {
            backStack.add(previousScreen)
        } else {
            backStack.add(Screen.Cars)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1F1F1F))
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "RMC Logo",
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(id = R.drawable.text),
                contentDescription = "RMC Text",
                modifier = Modifier
                    .height(40.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(80.dp))
        }

        // ---------- EMAIL ----------
        TextField(
            value = state.email,
            onValueChange = { viewModel.onEmailChanged(it) },
            placeholder = { Text("Email") },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF2C2C2C),
                unfocusedContainerColor = Color(0xFF2C2C2C),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Color.White,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ---------- PASSWORD ----------
        TextField(
            value = state.password,
            onValueChange = { viewModel.onPasswordChanged(it) },
            placeholder = { Text("Password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF2C2C2C),
                unfocusedContainerColor = Color(0xFF2C2C2C),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = Color.White,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // ---------- LOGIN BUTTON ----------
        Button(
            onClick = { viewModel.login() },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            enabled = !state.loading,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD32F2F),
                disabledContainerColor = Color(0x55D32F2F)
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            if (state.loading) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                Text("Login", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
        }

        // ---------- ERROR MESSAGE ----------
        if (state.error != null) {
            Spacer(Modifier.height(16.dp))
            Text(state.error!!, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ---------- TERMS OF SERVICE ----------
        val annotatedTerms = buildAnnotatedString {
            append("By clicking continue, you agree to our ")
            pushStyle(SpanStyle(color = Color(0xFFD32F2F)))
            append("Terms of Service")
            pop()
            append(" and ")
            pushStyle(SpanStyle(color = Color(0xFFD32F2F)))
            append("Privacy Policy")
            pop()
        }

        Text(
            annotatedTerms,
            color = Color.White,
            fontSize = 15.sp,
            lineHeight = 16.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ---------- SIGN UP ----------
        val annotatedSignUp = buildAnnotatedString {
            append("Don't have an account yet? ")
            val start = length
            val clickableText = "Sign up now!"
            pushStyle(SpanStyle(color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold))
            append(clickableText)
            pop()
            addStringAnnotation(
                tag = "SIGN_UP",
                annotation = "signup",
                start = start,
                end = start + clickableText.length
            )
        }

        ClickableText(
            text = annotatedSignUp,
            style = androidx.compose.ui.text.TextStyle(
                color = Color.White,
                fontSize = 15.sp
            ),
            onClick = { offset ->
                annotatedSignUp.getStringAnnotations(tag = "SIGN_UP", start = offset, end = offset)
                    .firstOrNull()?.let {
                        backStack.add(Screen.Signup)
                    }
            }
        )
    }
}
