import kotlinx.coroutines.*

// 1. Data class para almacenar la información del usuario

data class PerfilUsuario(
    val nombreUsuario: String,
    val email: String
)

// 2. Sealed class para representar los estados del login
sealed class ResultadoLogin {
    data class Exito(val perfil: PerfilUsuario) : ResultadoLogin()
    data class Error(val mensaje: String) : ResultadoLogin()
    object Autenticando : ResultadoLogin()
}

// 3. Función suspend para simular autenticación asíncrona
suspend fun autenticarUsuario(usuario: String, contrasena: String): ResultadoLogin {
    // Simulamos que estamos autenticando
    println("Estado: Autenticando...")
    delay(2000L)

    return if (usuario == "admin" && contrasena == "1234") {
        ResultadoLogin.Exito(PerfilUsuario("admin", "admin@ejemplo.com"))
    } else {
        ResultadoLogin.Error("Credenciales incorrectas")
    }
}

// 4. Ejecución y Manejo de Resultados
fun main() = runBlocking {
    // Caso 1: Credenciales correctas
    val resultado1 = autenticarUsuario("admin", "1234")
    when (resultado1) {
        is ResultadoLogin.Exito -> {
            resultado1.perfil.let { perfil ->
                println("Login exitoso!")
                println("Usuario: ${perfil.nombreUsuario}, Email: ${perfil.email}")
            }
        }
        is ResultadoLogin.Error -> println("Error: ${resultado1.mensaje}")
        ResultadoLogin.Autenticando -> println("Autenticando...")
    }


    // Caso 2: Credenciales incorrectas
    val resultado2 = autenticarUsuario("usuario", "0000")
    when (resultado2) {
        is ResultadoLogin.Exito -> {
            resultado2.perfil.let { perfil ->
                println("Login exitoso!")
                println("Usuario: ${perfil.nombreUsuario}, Email: ${perfil.email}")
            }
        }
        is ResultadoLogin.Error -> println("Error: ${resultado2.mensaje}")
        ResultadoLogin.Autenticando -> println("Autenticando...")
    }
}
