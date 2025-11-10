package com.example.aula1510

import com.example.aula1510.LoginScreen
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aula1510.ui.theme.Aula1510Theme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random



//definição de rotas
sealed class Screen(val route: String) {
    object Login : Screen("login_screen")
    object Home : Screen("home_screen")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Aula1510Theme {
                AppNavigation()
            }
        }
    }
}


@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route,
        modifier = Modifier.fillMaxSize()
    ) {

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { user ->
                    if (onEnterClick(user)) {
                        Toast.makeText(context, "✅ Login bem sucedido!", Toast.LENGTH_SHORT).show()


                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    } else {
                        Toast.makeText(context, "❌ Usuário ou senha incorretos.", Toast.LENGTH_SHORT).show()
                    }
                }
            )
        }


        composable(Screen.Home.route) {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                MelhorApp(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}


@Composable
fun MelhorApp(modifier: Modifier = Modifier) {

    val alunos = listOf("Alessandro", "Gustavo", "Douglas", "Luiz Carlos (eu)", "Iranildo")
    val imagens = mapOf(
        "Alessandro" to R.drawable.alessandro,
        "Gustavo" to R.drawable.gustavo,
        "Douglas" to R.drawable.douglas,
        "Luiz Carlos (eu)" to R.drawable.luis,
        "Iranildo" to R.drawable.iranildo
    )

    var sorteado = remember { mutableStateOf<String?>(null)}

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(0.dp) // Seu padding extra
            .background(Color(red = 54, green = 57, blue = 64)),

        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Quem é o melhor de todos os tempos?",
            fontFamily= FontFamily.SansSerif,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            modifier = Modifier.padding(bottom = 16.dp, top = 100.dp)
        )

        Text(
            text = "Guilherme Domingos abandonou seu posto de melhor de todos e virou dono do LAPIS. Quem irá substituí-lo? A sorte dirá. Clique no botão e verifique", fontFamily = FontFamily.SansSerif,
            fontSize = 15.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(bottom = 24.dp).padding(10.dp),
            color = Color.White



        )

        Button(
            onClick = {

                val id = Random.nextInt(until = alunos.size)
                sorteado.value = alunos[id]
            },
            modifier = Modifier
                .padding(top = 16.dp, bottom = 20.dp)
                .width(width = 210.dp)
                .height(60.dp),


            colors = ButtonDefaults.buttonColors(

                containerColor = Color(51, 110, 166),

                contentColor = Color.White
            )
        ) {
            Text(
                text = "Verificar",
                fontFamily = FontFamily.SansSerif,
                fontSize = 20.sp
            )
        }

        if(sorteado.value!=null){
            var alunoAtual = sorteado.value!!
            val imageRes = imagens[alunoAtual]

            if (imageRes!=null){
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = "Foto de $alunoAtual",
                    modifier = Modifier.size(220.dp),
                )
            }

            Text(
                text = "O novo melhor de todos: $alunoAtual",
                fontFamily = FontFamily.SansSerif,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Aula1510Theme {
        MelhorApp()
    }
}