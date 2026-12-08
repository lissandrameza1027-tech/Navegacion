package udg.cuvalles.myregistro

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        composable<HomeRoute> { backStackEntry ->
            val nuevoId by backStackEntry.savedStateHandle
                .getStateFlow("id", "")
                .collectAsState()
            val nuevoNombre by backStackEntry.savedStateHandle
                .getStateFlow("nombre", "")
                .collectAsState()
            val nuevoPrecio by backStackEntry.savedStateHandle
                .getStateFlow("precio", "")
                .collectAsState()

            HomeScreen(
                nuevoId = nuevoId,
                nuevoNombre = nuevoNombre,
                nuevoPrecio = nuevoPrecio,
                onNavigateToRegistro = {
                    navController.navigate(
                        route = RegistroRoute(
                            id = "",
                            nombre = "",
                            precio = ""
                        )
                    )
                }
            )
        }

        composable<RegistroRoute> { backStackEntry ->
            val registroArgs: RegistroRoute = backStackEntry.toRoute()
            RegistroScreen(
                initialId = registroArgs.id,
                initialNombre = registroArgs.nombre,
                initialPrecio = registroArgs.precio,
                onRegistrarProducto = { id, nombre, precio ->
                    navController.previousBackStackEntry?.savedStateHandle?.apply {
                        set("id", id)
                        set("nombre", nombre)
                        set("precio", precio)
                    }
                    navController.popBackStack()
                }
            )
        }
    }
}