package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.MainViewModel

@Composable
fun HomePage(viewModel: MainViewModel) {

    val cityList = viewModel.cities

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        items(cityList, key = { it.name }) { city ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = city.name,
                        fontSize = 22.sp
                    )

                    Text(
                        text = city.weather ?: "Carregando clima..."
                    )
                }

                IconButton(
                    onClick = {
                        viewModel.toggleFavorite(city)
                    }
                ) {
                    Icon(
                        imageVector = if (city.isFavorite)
                            Icons.Filled.Favorite
                        else
                            Icons.Rounded.FavoriteBorder,

                        contentDescription = "Favoritar cidade",
                        tint = if (city.isFavorite)
                            Color.Red
                        else
                            Color.Gray
                    )
                }
            }
        }
    }
}
