package com.example.app1

import android.icu.util.Output
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app1.ui.theme.App1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Column(modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .background(Color(0xFFB8EBEB))) {
                        Row(modifier = Modifier) {
                            Imagem()

                            Column {
                                Nome(modifier = Modifier, msg = "Nome:", nome = "Isaac Iuri Alves de Oliveira")
                            }
                        }

                        Column(modifier = Modifier.padding(innerPadding)) {
                            TextoMain(
                                modifier = Modifier,
                                msg = "Olá! Meu nome é Isaac Iuri Alves de Oliveira, tenho 17 anos" +
                                        " (março/2026) e estudo na Escola SESI, em Presidente Prudente," +
                                        " no bairro Vila Real. Sou integrante da equipe de robótica" +
                                        " RedHammer, que considero minha segunda família.\n" +
                                        "Minha trajetória escolar sempre esteve ligada à tecnologia. " +
                                        "Desde de o 1º ano do Ensino Fundamental estudo no SESI, " +
                                        "mas foi aos 13 anos, no 8º ano, que realmente descobri minha " +
                                        "paixão pela robótica.")

                            Social(
                                modifier = Modifier,
                                msg = "Instagram: zazacks.pag"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Imagem(){

    Image(
        painter = painterResource(id = R.drawable.foto),
        contentDescription = stringResource(id = R.string.app_name),
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(250.dp)
            .clip(CircleShape)
    )
}

/*Função: Nome*/
@Composable
fun Nome(modifier: Modifier, msg:String, nome:String){

    /*Texto*/
    Text(
        buildAnnotatedString { withStyle (style = ParagraphStyle(lineHeight = 50.sp)) /*Espaçamento entre linhas*/ {
            append(text = nome) /*Texto*/
        } },
        modifier = modifier.padding(10.dp) /*Espaçamento ao redor*/,
        fontSize = 38.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Right /*Alinhamento do Texto para à Direita*/
    )
}

@Composable
fun TextoMain(modifier: Modifier, msg:String){
    Text(
        buildAnnotatedString { withStyle (style = ParagraphStyle(lineHeight = 40.sp)) /*Espaçamento entre linhas*/ {
            append(text = msg) /*Texto*/
        } },
        modifier = modifier
            .width(500.dp)
            .padding(10.dp),
        fontSize = 18.sp,
        textAlign = TextAlign.Center
    )

}

@Composable
fun Social(modifier: Modifier, msg: String){
    Text(
        text = msg,
        modifier = modifier
            .width(500.dp),
        textAlign = TextAlign.Center,
        fontStyle = FontStyle.Italic
    )
}