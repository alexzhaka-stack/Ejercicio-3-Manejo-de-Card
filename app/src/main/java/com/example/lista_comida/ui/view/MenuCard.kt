package com.example.lista_comida.ui.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lista_comida.model.Platillo

@Composable
fun MenuCard(
    platillo: Platillo,
    modifier: Modifier= Modifier
){
    Card(modifier){
        Row {
            Image(
                painter= painterResource(platillo.drawableResourceId),
                contentDescription = stringResource(platillo.stringResourceId),
                modifier = Modifier
                    .size(140.dp)              // 👈 tamaño cuadrado
                    .clip(CircleShape),
                contentScale = ContentScale.Crop


            )
            Column{
            Text(
                text= LocalContext.current.getString(platillo.stringResourceId),
                style= MaterialTheme.typography.headlineLarge

            )
            Text(
                text= LocalContext.current.getString(platillo.precioResourceId),
                style= MaterialTheme.typography.headlineMedium

            )
            Text(
                text= LocalContext.current.getString(platillo.ofertaResourceId),
                style= MaterialTheme.typography.headlineMedium.copy(
                    color = Color.Blue
                )

            )}
        }
    }
}