package com.example.registro

import android.os.Bundle // Manejo del ciclo de vida
import android.text.TextUtils
import androidx.activity.ComponentActivity // Actividad principal
import androidx.activity.compose.setContent // Para definir UI con Compose
import androidx.compose.foundation.Image // Para mostrar imágenes
import androidx.compose.foundation.background // Para aplicar color de fondo
import androidx.compose.foundation.layout.* // Column, Spacer, etc.
import androidx.compose.material3.* // Componentes Material 3
import androidx.compose.runtime.* // Estados
import androidx.compose.ui.Alignment // Alineación
import androidx.compose.ui.Modifier // Modificadores para diseño
import androidx.compose.ui.graphics.Color // Colores personalizados
import androidx.compose.ui.res.painterResource // Para cargar imágenes
import androidx.compose.ui.text.input.PasswordVisualTransformation // Ocultar contraseña
import androidx.compose.ui.tooling.preview.Preview // Vista previa
import androidx.compose.ui.unit.dp // Unidades de medida
import androidx.compose.ui.unit.sp // Tamaño de texto
import com.example.registro.ui.theme.RegistroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RegistroTheme{
                LoginScreen()
            }
        }
    }
}
@Composable
fun LoginScreen() {
    // ---------- ESTADOS ----------
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }
    var clave2 by remember { mutableStateOf("") }
    var sede by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    // ---------- LAYOUT PRINCIPAL ----------
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8D7DF))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // ---------- LOGO ----------
        Image(
            painter = painterResource(id = R.drawable.mono),
            contentDescription = "Logo",
            modifier = Modifier
                .height(100.dp)
                .padding(bottom = 32.dp)
        )

        // ---------- CAMPO NOMBRE ----------
        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre Completo") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ---------- CAMPO CORREO ----------
        TextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo Electronico") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ---------- CAMPO CONTRASEÑA ----------
        TextField(
            value = clave,
            onValueChange = { clave = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = clave2,
            onValueChange = { clave2 = it },
            label = { Text("Confirmar Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(modifier = Modifier.height(12.dp))

        // ---------- CAMPO SEDE ----------
        TextField(
            value = sede,
            onValueChange = { sede = it },
            label = { Text("Sede") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ---------- BOTÓN DE REGISTRO ----------
        Button(onClick = {
            if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(clave) || TextUtils.isEmpty(clave2) || TextUtils.isEmpty(sede ) || TextUtils.isEmpty(correo)) { // Validación simple
                mensaje = "Todos los campos son Obligatorios"
            } else if (clave != clave2) {
                mensaje = "Las contraseñas tienen que ser iguales ❌"
            } else {
                mensaje = "Se registro Correctamente, Bienvenido $nombre, Se Registro con el correo $correo, En la sede $sede ✅"
            }

        },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE02222),
                contentColor = Color(0xFFFFFFFF)
            )
        )

        {
            Text("Registrar")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ---------- MENSAJE DE VALIDACIÓN ----------
        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                fontSize = 18.sp,
                color = if (mensaje.contains("✅")) Color(0xFF26B62B) else Color(0xFFB00808)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    RegistroTheme{
        LoginScreen()
    }
}

