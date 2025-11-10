package com.example.aula1510

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Password
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: (User) -> Unit = {}
) {
//    isso serve para a alteração do fundo da tala,
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(red = 54, green = 57, blue = 64)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            var name by remember { mutableStateOf("") }
            var pass by remember { mutableStateOf("") }

            Text(
                text = "O melhor",
                fontSize = 50.sp,
                color = Color.White,

                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
            )
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { Text("Usuário", color = Color.White, fontFamily = FontFamily.SansSerif) },
                textStyle = LocalTextStyle.current.copy(color = Color.White),
                leadingIcon = {
                    Icon(Icons.Default.AccountCircle, contentDescription = "Usuário", tint = Color.White)
                },
                shape = RoundedCornerShape(100.dp),
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.White,
                    focusedBorderColor = Color(51, 110, 166)
                )
            )

            OutlinedTextField(
                value = pass,
                onValueChange = { pass = it },
                visualTransformation = PasswordVisualTransformation(),
                placeholder = { Text("Senha", color = Color.White, fontFamily = FontFamily.SansSerif) },
                textStyle = LocalTextStyle.current.copy(color = Color.White),
                leadingIcon = {
                    Icon(Icons.Default.Password, contentDescription = "Senha", tint = Color.White)
                },
                shape = RoundedCornerShape(100.dp),
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.White,
                    focusedBorderColor = Color(51, 110, 166)
                )
            )

            Button(
                onClick = { onLoginSuccess(User(name, pass)) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(51, 110, 166),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Text(
                    text = "Entrar",
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 20.sp

                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}
