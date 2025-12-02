package com.example.cardssliders

import android.content.ClipData
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cards.SliderAvanzado
import com.example.cards.SliderBasico
import com.example.cardssliders.ui.theme.CardsSlidersTheme

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CardsSlidersTheme {
                Column{
                    Spacer(modifier = Modifier.height(20.dp))
                    miCard()
                    Spacer(modifier = Modifier.height(2.dp))
                    miBadgeBox()
                    Spacer(modifier = Modifier.height(2.dp))
                    miDropDown()
                    Spacer(modifier = Modifier.height(2.dp))
                    SliderBasico()
                    Spacer(modifier = Modifier.height(2.dp))
                    SliderAvanzado()
                    Spacer(modifier = Modifier.height(2.dp))
                    MiFormulario()
                    Spacer(modifier = Modifier.height(2.dp))
                    ItemCard {
                        when(it) {
                            1 -> Log.e("Fernando","Click en card")
                            2 -> Log.e("Fernando","LongClick en card")
                            3 -> Log.e("Fernando","DoubleClick en card")
                            4 -> Log.e("Fernando","Botón clickado en card")
                        }
                    }
                }
            }
        }
    }
}





@Composable
fun miCard(){
    Card(modifier = Modifier
        //.size(50.dp)
        .padding(20.dp)
        .fillMaxWidth() // Ocupa todo el ancho disponible
        .height(100.dp)
        ,
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        shape = RoundedCornerShape(30.dp),
        //shape =MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        border = BorderStroke(3.dp, Color.Green),
        onClick = {
            Log.e("Fernando","Pulsado el contenido del Card")
        },
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(text = "Texto 1")
            Text(text = "Texto 2")
            Text(text = "Texto 3")
        }
    }
}

@Composable
fun miBadgeBox(){
    // Prueba quitando y poniendo todos los colores.
    BadgedBox(modifier = Modifier.padding(15.dp),  badge = { Badge() { Text("2") } }) {
//    BadgedBox(modifier = Modifier.padding(15.dp).background(color = Color.Cyan),
//        badge = { Badge(Modifier.background(Color.Green), containerColor = Color.Red) { Text("9") } }) {
        Icon(
            Icons.Filled.Info,
            contentDescription = "Favorite"
        )
    }
}

@Composable
fun miDropDown(){
    var selectedText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var usuarios = listOf<String>("Asier", "Mar", "José", "Sergio", "Ángel", "Celia")

    Column(modifier = Modifier.padding(10.dp)) {
        OutlinedTextField(
            value = selectedText,
            onValueChange = {selectedText = it},
            enabled = false,
            readOnly = true,
            modifier = Modifier
                .clickable {
                    expanded = true
                }
                .fillMaxWidth()
        )
        DropdownMenu(expanded = expanded, onDismissRequest = {
//            expanded = false
        })
        {
            usuarios.forEach {
                DropdownMenuItem(text = { Text(text = it) }, onClick = {
                    expanded = false
                    selectedText = it
                })
            }
        }
    }
}


//------------------------------------------------------
@Composable
fun MiFormulario(){
    var texto by remember { mutableStateOf("") }
    var contador by remember { mutableStateOf(0) }
    Column {
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "Prueba de funciones callback, consulta la consola")
        MiCajaTexto {
            valor -> texto = valor
            Log.w("Fernando","Valor de texto: $texto")
        }
        Spacer(modifier = Modifier.height(3.dp))
        MiBoton {
            contador = it
            Log.d("Fernando", "Botón 1 presionado $contador veces")
        }
        Spacer(modifier = Modifier.height(3.dp))
        MiBoton2 { t,v ->
            Log.i("Fernando","Recibido de botón 2: $t, $v")
        }
        MiBoton3("Pulsa") { te,va ->
            Log.i("Fernando","Recibido de tercer botón: $te, $va")
        }
    }
}

@Composable
fun MiCajaTexto(onCambiaCaja:(String)->Unit){

    var text by remember { mutableStateOf("") } // Estado para el TextField

    TextField(
        value = text,
        onValueChange = {
            text = it
            onCambiaCaja(text)
        },
        label = { Text("Nombre") },
        placeholder = { Text("Escribe tu nombre") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun MiBoton(onCambia:(Int)->Unit){
    var contador by remember { mutableStateOf(0) }
    Button(
        onClick = {
            contador++
            onCambia(contador)
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Presióname")
    }
}

@Composable
fun MiBoton2(onCambia:(String, Int)->Unit){
    var contador by remember { mutableStateOf(0) }
    var textoGenerado by remember { mutableStateOf("") }

    Button(
        onClick = {
            contador++
            textoGenerado += "*"
            onCambia(textoGenerado, contador)
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Púlsame")
    }
}

@Composable
fun MiBoton3(textoBoton:String, onCambia:(String, Int)->Unit) {
    var contador by remember { mutableStateOf(0) }
    var textoGenerado by remember { mutableStateOf("") }

    Button(
        onClick = {
            contador++
            textoGenerado += "@"
            onCambia(textoGenerado, contador)
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(textoBoton)
    }
}


//----------------- Opciones de cards --------
@Composable
fun ItemCard( onItemSeleccionado:(Int)->Unit){
    var isLongClick by remember { mutableStateOf(false) }
    var isClick by remember { mutableStateOf(false) }
    var isDoubleClick by remember { mutableStateOf(false) }
    var context = LocalContext.current

    Card(border = BorderStroke(2.dp, Color.Blue),
        modifier = Modifier
            .fillMaxWidth()
            //'clickable' y 'combinedClickable' son excluyentes.
//            .clickable {
//                onItemSeleccionado(u,1) //Función lamda llamada desde RVUsuarios.
//            }
            .combinedClickable(
                onDoubleClick = {
                    //Log.e("Fernando","Doble click pulsado en card")
                    isDoubleClick = true
                    onItemSeleccionado(3)
                },
                onLongClick = {
                    //Log.e("Fernando","LongPress pulsado en card")
                    isLongClick = true
                    onItemSeleccionado(2)
                },
                onClick = {
                    //Log.e("Fernando","Click pulsado en card")
                    isClick = true
                    onItemSeleccionado(1)
                }

            )

            .padding(top = 1.dp, bottom = 1.dp, start = 1.dp, end = 1.dp)
    )
    {


        Button(onClick = {onItemSeleccionado(4) }) {
            Text(text = "Seleccionar")
        }
    }
}