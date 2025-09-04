package com.example.lista_comida

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lista_comida.data.DataSource
import com.example.lista_comida.ui.theme.Lista_ComidaTheme
import com.example.lista_comida.ui.view.MenuCardList

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lista_ComidaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MenuApp(Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Composable
fun MenuApp(modifier: Modifier){
    MenuCardList(
        DataSource().loadPlatillos(),
        modifier
    )
}