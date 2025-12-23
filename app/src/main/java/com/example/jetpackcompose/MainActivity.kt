package com.example.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           MisecondComposable()
        }
    }
}

@Composable
fun MiFirtsComposable(){

    Column(modifier = Modifier.fillMaxSize().padding(top = 50.dp)) {


        Row {
            Text(text = "Fila 1")
            Text(text = "Fila 2")
            Text(text = "Fila 3")
            Text(text = "Fila 4")
            Spacer(modifier = Modifier.width(77.dp))
            Text(text = "Fila 5")
            Text(text = "Fila 6")
            Text(text = "Fila 7")
            Text(text = "Fila 8")
        }


        Spacer(modifier = Modifier.height(77.dp))

        Column{
            Text(text = "Hola Coco77")
            Text(text = "Que gusto verte de nuevo crack")
        }

    }
}

@Preview
@Composable
fun MisecondComposable(){
    Box(modifier = Modifier.fillMaxSize().padding(50.dp)){
        Text(text = "Hola Coco77 start", modifier = Modifier.align(Alignment.TopStart))
        Image(painter = painterResource(R.drawable.house), contentDescription = "house",
         modifier = Modifier.align(Alignment.Center).fillMaxSize(),




            )
        Text(text = "Hola Coco77 center", modifier = Modifier.align(Alignment.Center))
        Text(text = "Hola Coco77 end", modifier = Modifier.align(Alignment.BottomEnd))


    }
}

@Composable
fun MyFirstComposablePreview(){

    MiFirtsComposable()
}