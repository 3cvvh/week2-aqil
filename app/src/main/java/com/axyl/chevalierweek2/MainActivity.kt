package com.axyl.chevalierweek2

import android.os.Bundle
import android.text.style.IconMarginSpan
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.axyl.chevalierweek2.ui.theme.ChevalierWeek2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChevalierWeek2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Identity("Muhammad Aqil Fatahilah",607062600008,"saya suka nasi goreng",
                        Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun Identity(name: String, nim: Long, bio: String, modifier: Modifier = Modifier.padding()) {
    Column(verticalArrangement = Arrangement.Center,horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {
        Image(painter = painterResource(R.drawable.for_latihan), contentDescription = "charliepuwth",modifier = Modifier.size(300.dp).clip(RoundedCornerShape(300.dp)), contentScale = ContentScale.Crop)
    Text(
        text = "nama: $name!\nnim: $nim\nbio:\n$bio",
        modifier = modifier
    )
        OutlinedButton(onClick = {},Modifier.clip(RoundedCornerShape(20.dp))) {
            Icon(imageVector = Icons.Default.Search,"idk")
            Text("Find Me Brother",)
        }

    }
}

@Preview(showBackground = true)
@Composable
fun IdentityPreview() {
    ChevalierWeek2Theme {
        Identity("",0,"", modifier = Modifier.padding(3.dp))
    }
}