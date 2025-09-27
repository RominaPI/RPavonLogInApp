package com.example.login.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.example.login.R
import com.example.login.ui.theme.LogInTheme

@Composable
fun HomeScreen(navController: NavController) {
    Box()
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

            Spacer(modifier = Modifier.height(80.dp))
            AsyncImage(
                model = "https://images.vexels.com/media/users/3/134450/isolated/preview/dd8b8da5bb6105a6fce943700f76f487-cono-de-helado-de-dibujos-animados.png",
                contentDescription = "My Image",
                placeholder = painterResource(R.drawable.ic_launcher_background),
                modifier = Modifier
                    .padding(top = 10.dp, bottom = 10.dp)
                    .height(100.dp)
                    .width(100.dp)



            )
            Box(
                modifier = Modifier
                    .padding(top = 100.dp)
                    .fillMaxSize()

                    .clip(RoundedCornerShape(topStart = 80.dp))


                    .background(Color.White),
                contentAlignment = Alignment.TopCenter // o Alignment.CenterHorizontally


            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Text(
                        text = "Login",
                        modifier = Modifier
                            .padding(40.dp),
                        fontSize = 40.sp,

                        )
                    Box(
                        modifier = Modifier
                            .padding(10.dp)
                            .width(330.dp)
                            .height(80.dp)
                            .clip(RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.TopStart


                    ) {
                        Column {

                            Text(
                                text = "Email",
                                modifier = Modifier
                                    .padding(10.dp),
                                fontSize = 16.sp,

                                )


                            OutlinedTextField(
                                value = "",
                                onValueChange = { },
                                placeholder = { Text("Escribe tu correo") },
                                singleLine = true,
                                modifier = Modifier

                                    .height(16.dp)
                                    .padding( 10.dp)
                                    .fillMaxWidth()
                            )

                        }
                    }
                    Box(
                        modifier = Modifier
                            .padding(10.dp)
                            .width(330.dp)
                            .height(80.dp)
                            .clip(RoundedCornerShape(10.dp)),

                        contentAlignment = Alignment.TopStart


                    ) {
                        Column {

                            Text(
                                text = "Password",
                                modifier = Modifier
                                    .padding(10.dp),
                                fontSize = 16.sp,

                                )


                            OutlinedTextField(
                                value = "",
                                onValueChange = { },
                                placeholder = { Text("Escribe tu correo") },
                                singleLine = true,
                                visualTransformation = PasswordVisualTransformation(), // 🔹 puntitos

                                modifier = Modifier
                                    .height(16.dp)
                                    .padding( 10.dp)
                                    .fillMaxWidth()
                            )

                        }

                    }
                    Box(
                        modifier = Modifier
                            .padding(30.dp)
                            .width(330.dp)
                            .height(60.dp)
                            .clip(RoundedCornerShape(10.dp))

                            .background(Color.Blue),
                        contentAlignment = Alignment.Center




                    ){
                        Text(
                            text = "Login",
                            modifier = Modifier
                                .padding(10.dp)

                                .align(Alignment.Center)
                            ,
                            fontSize = 17.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Light


                        )
                    }
                    Text(
                        text = "Don´t have any account? Sign Up",
                        modifier = Modifier
                            .padding(10.dp)
                            .clickable(enabled = true,
                                onClick = {
                                    navController.navigate(InformationViewRoute)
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
}@Preview(showBackground = true)
@Composable
fun LogInPreview() {
    LogInTheme {
        HomeScreen(navController = rememberNavController())
    }
}
