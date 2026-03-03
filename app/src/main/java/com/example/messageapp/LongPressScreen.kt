package com.example.messageapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun LongPressScreen(modifier: Modifier = Modifier) {
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(15) {
                Row(
                    modifier = modifier
                        //.background(Color.Red.copy(alpha = 0.7f))
                        // alpha refers to the transparency of a color, with 0 being fully transparent and 255 being fully opaque.
                        .padding(16.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color.LightGray,
                                shape = CircleShape)
                         //   .weight(1f)
                    )
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        //if you want to add space between your things inside of column...you can give it a spacing arrangement
                        modifier = Modifier
                           // .weight(3f)
                        //  .background(Color.Yellow)
                    ) {
                        Text(
                            text = "Contact Name ${it + 1}",
                            //fontWeight = FontWeight.Bold,
                           // textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None
                        )
                        Text(
                            text = "Contacts Number ${it + 1}",
                           // textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None
                        )
                    }
                }
            }
        }
    }
}