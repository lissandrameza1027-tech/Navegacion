package udg.cuvalles.myregistro

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
data class RegistroRoute(
    val id: String = "",
    val nombre: String = "",
    val precio: String = ""
)