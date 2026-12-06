package com.gerardo.ecommerceappmvvm

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import dagger.hilt.android.AndroidEntryPoint

/**
 * Activity vacía e inyectada por Hilt, usada solo por los tests instrumentados.
 * Vive en el source set debug para pertenecer al proceso de la app bajo prueba.
 */
@AndroidEntryPoint
class HiltTestActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Evita que la pantalla se apague durante la ejecución de los tests Compose.
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }
}
