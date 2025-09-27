package com.example.login.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InfoBox(
    label: String,
    holder : String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Box(
            modifier = Modifier
                .padding(10.dp)
                .width(330.dp)
                .height(80.dp)
                .clip(RoundedCornerShape(10.dp))

                , contentAlignment = Alignment.TopStart


        ) {
            Column {

                Text(
                    text = label,
                    modifier = Modifier.padding(10.dp),
                    fontSize = 16.sp,

                    )


                OutlinedTextField(
                    value = "",
                    onValueChange = { },
                    placeholder = { Text(holder) },
                    singleLine = true,
                    modifier = Modifier

                        .height(16.dp)
                        .padding(10.dp)
                        .fillMaxWidth()
                )

            }
        }
    }
}