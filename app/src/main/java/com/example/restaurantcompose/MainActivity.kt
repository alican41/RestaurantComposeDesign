package com.example.restaurantcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.restaurantcompose.ui.theme.RestaurantComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RestaurantComposeTheme {
                Surface (modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ){
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxSize()
                            .padding(16.dp)
                    ){
                        Spacer(modifier = Modifier.height(32.dp))

                        Image(
                            painter = painterResource(id = R.drawable.illustration),
                            contentDescription = "Sign Up Illustration",
                            modifier = Modifier.fillMaxWidth()
                                .height(200.dp)
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        Text(
                            text = "Sign up",
                            style = TextStyle(
                                fontSize = 32.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.Black
                            ),
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            textAlign = TextAlign.Start
                        )

                        val email = remember { mutableStateOf("") }
                        val fullName = remember { mutableStateOf("") }
                        val mobile = remember { mutableStateOf("") }
                        val password = remember { mutableStateOf("") }

                        TextField(value = email.value,
                            onValueChange = {
                                email.value = it
                            },
                            label = {Text("Email")},
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Transparent,
                                focusedContainerColor = Color.Transparent
                            ), leadingIcon = {
                                Image(painter = painterResource(R.drawable.work),
                                    contentDescription = "Email Icon",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        TextField(value = fullName.value,
                            onValueChange = {
                                fullName.value = it
                            },
                            label = {Text("Full name")},
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Transparent,
                                focusedContainerColor = Color.Transparent
                            ), leadingIcon = {
                                Image(painter = painterResource(R.drawable.profile),
                                    contentDescription = "Full name Icon",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        TextField(value = mobile.value,
                            onValueChange = {
                                mobile.value = it
                            },
                            label = {Text("Mobile")},
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Transparent,
                                focusedContainerColor = Color.Transparent
                            ), leadingIcon = {
                                Image(painter = painterResource(R.drawable.calling),
                                    contentDescription = "Mobile Icon",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )


                        Spacer(modifier = Modifier.height(6.dp))

                        TextField(value = password.value,
                            onValueChange = {
                                password.value = it
                            },
                            label = {Text("Password")},
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Transparent,
                                focusedContainerColor = Color.Transparent
                            ), leadingIcon = {
                                Image(painter = painterResource(R.drawable.password),
                                    contentDescription = "Password Icon",
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "By Signing up, you're agree to our Term & Conditions and Privacy Policy",
                            fontSize = 14.sp,
                            color = Color.Black,
                            modifier = Modifier.fillMaxWidth().padding(20.dp)

                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(onClick = {},
                            modifier = Modifier.fillMaxWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(Color(red = 100, green = 252, blue = 217))
                            ) {
                            Text("Continue",
                                color = Color.Black,
                                fontSize = 20.sp)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row (
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ){
                            Text("Joined before?", color = Color.Black, fontSize = 14.sp)
                            TextButton(onClick = {
                                //navigation
                            }) {
                                Text("Login", color = Color.Black, fontSize = 14.sp)
                            }
                        }

                    }
                }
            }
        }
    }
}


