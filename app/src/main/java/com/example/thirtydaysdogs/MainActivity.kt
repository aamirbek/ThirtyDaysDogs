package com.example.thirtydaysdogs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource


data class DogTip(
    val day: Int,
    val title: String,
    val description: String
)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DogApp()
        }
    }
}


val dogTips = List(30) { index ->
    DogTip(
        day = index + 1,
        title = "Dog Tip ${index + 1}",
        description = "Play with your dog and take care of it."
    )
}


@Composable
fun DogApp() {

    LazyColumn {

        items(dogTips) { tip ->
            DogCard(tip)
        }

    }
}


@Composable
fun DogCard(tip: DogTip) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.poncho),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
            Text(
                text = "Day ${tip.day}"
            )

            Text(
                text = tip.title
            )

            Text(
                text = tip.description
            )
        }
    }
}