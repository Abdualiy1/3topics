package com.brnr.a3topics

import android.R.attr.title
import android.graphics.ColorSpace
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlin.uuid.Uuid.Companion.random

data class FlatModel(
    val id: Int,
    val title: String,
    val image: String,
    val price: String,
    val description: String,
    val location: String
)

val flatList = List(size = 30)
{ index ->
    FlatModel(
        id = index,
        title = "Flattwell",
        image = "https://picsum.photos/id/${index + 77}/1010/1010",
        price = "${160 + index * 5}",
        description = "Tazа hám jaqsı kvartira.",
        location = "London Central , Wardel 11"
    )
}

@Composable
fun FlatCard(house: FlatModel) {
    Card(modifier = Modifier.fillMaxSize().padding(16.dp).clickable()) {
        Row{
            AsyncImage(
                house.image,
                contentDescription = "",
                modifier = Modifier.size(150.dp)
                    .clip(RoundedCornerShape(16.dp))

            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    house.title,
                    fontSize = 18.sp
                )
                Text("$${house.price}",
                    fontSize = 18.sp)
                Text(
                    house.description,
                    fontSize = 18.sp
                )
                Text(
                    house.location,
                    fontSize = 18.sp
                )
            }
        }
    }
}
@Composable
fun DetailsPage(id:Int){
    Text(id.toString())
}