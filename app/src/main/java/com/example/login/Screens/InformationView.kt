package com.example.login.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.login.Components.InfoBox
import com.example.login.Components.PasswordBox
import com.example.login.ui.theme.LogInTheme

@Composable
fun Information(navController: NavController) {
    Box(

    )
    {
        AsyncImage(
            model = "https://i.pinimg.com/1200x/02/89/03/0289036010cb6952134d1d58ded38ccb.jpg",
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop, // recorta/escala para cubrir toda la pantalla
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                ,
            horizontalAlignment = CenterHorizontally

        ) {

            Text(
                text = "Sign up",
                modifier = Modifier
                    .padding(40.dp),
                fontSize = 40.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold

                )
            Box(
                modifier = Modifier
                    .padding(top = 40.dp)
                    .fillMaxSize()

                    .clip(RoundedCornerShape(topStart = 80.dp))


                    .background(Color.White),
                contentAlignment = Alignment.TopCenter


            ) {

                Column(
                    modifier = Modifier
                        .padding(40.dp)
                ) {
                    InfoBox("First name", "First name")
                    InfoBox("Last name", "Last name")
                    InfoBox("Email", "Email")

                    PasswordBox("Password", "Password")
                    PasswordBox("Confirm password", "Confirm password")
                    Text(
                        text = "Already have any account? Sign In",
                        modifier = Modifier
                            .padding(10.dp)
                            .clickable(enabled = true,
                                onClick = {
                                    navController.navigate(LogInViewRoute)
                                })

                        ,
                        fontSize = 17.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Light


                    )

                }
                }

            }
        }
    }
    @Preview(showBackground = true)
    @Composable
    fun InformationPreview() {
        LogInTheme {
            Information(navController = rememberNavController())
        }
    }
