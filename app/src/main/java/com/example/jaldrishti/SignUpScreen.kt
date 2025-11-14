//package com.example.jaldrishti
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.AccountCircle
//import androidx.compose.material.icons.filled.Email
//import androidx.compose.material.icons.filled.Lock
//import androidx.compose.material.icons.filled.Visibility
//import androidx.compose.material.icons.filled.VisibilityOff
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.text.input.VisualTransformation
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun SignUpScreen(
//     navController: NavController
//) {
//    val blue = Color(0xFF1565C0)
//    val midBlue = Color(0xFF1976D2)
//    val socialColors = listOf(Color(0xFF1877F3), Color(0xFF03A9F4), Color(0xFFEA4335)) // Facebook, Twitter, Google
//
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var passwordVisible by remember { mutableStateOf(false) }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFFF3F5F9))
//    ) {
//        // Card for the Sign Up Form
//        Card(
//            shape = RoundedCornerShape(28.dp),
//            elevation = CardDefaults.cardElevation(6.dp),
//            colors = CardDefaults.cardColors(containerColor = Color.White),
//            modifier = Modifier
//                .fillMaxWidth()
//                .fillMaxHeight(0.93f)
//                .align(Alignment.Center)
//                .padding(horizontal = 10.dp)
//        ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(horizontal = 28.dp, vertical = 18.dp),
//                horizontalAlignment = Alignment.CenterHorizontally,
//                verticalArrangement = Arrangement.SpaceBetween
//            ) {
//                // Logo
//                Box(
//                    modifier = Modifier
//                        .size(74.dp),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text("J", color = blue, fontWeight = FontWeight.Black, fontSize = 34.sp)
//                }
//                Spacer(Modifier.height(8.dp))
//
//                // Title and subtitle
//                Text(
//                    text = "Sign Up Now",
//                    fontWeight = FontWeight.Black,
//                    fontSize = 28.sp,
//                    color = Color.Black
//                )
//                Spacer(Modifier.height(4.dp))
//                Text(
//                    text = "Please fill the details and create account",
//                    color = Color.Gray,
//                    fontSize = 16.sp
//                )
//
//                Spacer(Modifier.height(16.dp))
//
//                // Name
//                OutlinedTextField(
//                    value = name,
//                    onValueChange = { name = it },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth(),
//                    leadingIcon = {
//                        Icon(Icons.Default.AccountCircle, contentDescription = "Name Icon", tint = blue)
//                    },
//                    placeholder = { Text("Fullname") },
//                    shape = RoundedCornerShape(14.dp),
//                )
//                Spacer(Modifier.height(12.dp))
//
//                // Email
//                OutlinedTextField(
//                    value = email,
//                    onValueChange = { email = it },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth(),
//                    leadingIcon = {
//                        Icon(Icons.Default.Email, contentDescription = "Email Icon", tint = blue)
//                    },
//                    placeholder = { Text("Email") },
//                    shape = RoundedCornerShape(14.dp),
//                  //  keyboardOptions = androidx.compose.ui.text.input.(keyboardType = KeyboardType.Email)
//                )
//                Spacer(Modifier.height(12.dp))
//
//                // Password
//                OutlinedTextField(
//                    value = password,
//                    onValueChange = { password = it },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth(),
//                    leadingIcon = {
//                        Icon(Icons.Default.Lock, contentDescription = "Password Icon", tint = blue)
//                    },
//                    trailingIcon = {
//                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
//                            Icon(
//                                if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
//                                contentDescription = if (passwordVisible) "Hide" else "Show",
//                                tint = blue
//                            )
//                        }
//                    },
//                    placeholder = { Text("Password") },
//                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
//                    shape = RoundedCornerShape(14.dp),
//                   // keyboardOptions = androidx.compose.ui.text.input.KeyboardOptions(keyboardType = KeyboardType.Password)
//                )
//                Spacer(Modifier.height(6.dp))
//                Text(
//                    "Password must be atleast 8 characters",
//                    color = Color.Gray,
//                    fontSize = 13.sp,
//                    modifier = Modifier.align(Alignment.Start)
//                )
//
//                Spacer(Modifier.height(16.dp))
//
//                Button(
//                    onClick = { navController.navigate("MainPage") },
//                    colors = ButtonDefaults.buttonColors(containerColor = midBlue),
//                    shape = RoundedCornerShape(16.dp),
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(52.dp)
//                ) {
//                    Text("Sign Up", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
//                }
//                Spacer(Modifier.height(6.dp))
//
//                Row(
//                    Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.Center,
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Text(
//                        "Already have an account? ",
//                        color = Color.Gray,
//                        fontSize = 14.sp
//                    )
//                    TextButton(onClick = {}) {
//                        Text("Log In", color = midBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
//                    }
//                }
//
//                Row(
//                    Modifier
//                        .fillMaxWidth()
//                        .padding(vertical = 12.dp),
//                    horizontalArrangement = Arrangement.Center
//                ) {
//                    Text("Or connect with", color = Color.Gray, fontSize = 15.sp)
//                }
//
//                Row(
//                    horizontalArrangement = Arrangement.SpaceEvenly,
//                    verticalAlignment = Alignment.CenterVertically,
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    // Facebook
//                    IconButton(
//                        onClick = { },
//                        modifier = Modifier.size(48.dp)
//                    ) {
//                        Icon(
//                            painterResource(id = R.drawable.logo), // Place your Facebook icon vector here
//                            contentDescription = "Facebook",
//                            tint = socialColors[0],
//                            modifier = Modifier.size(39.dp)
//                        )
//                    }
//                    // Twitter
//                    IconButton(
//                        onClick = {  },
//                        modifier = Modifier.size(48.dp)
//                    ) {
//                        Icon(
//                            painterResource(id = R.drawable.logo), // Place your Twitter icon vector here
//                            contentDescription = "Twitter",
//                            tint = socialColors[1],
//                            modifier = Modifier.size(39.dp)
//                        )
//                    }
//
//                    IconButton(
//                        onClick = {  },
//                        modifier = Modifier.size(48.dp)
//                    ) {
//                        Icon(
//                            painterResource(id = R.drawable.google), // Place your Google icon vector here
//                            contentDescription = "Google",
//
//                            modifier = Modifier.size(39.dp)
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
//
//package com.example.jaldrishti
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.AccountCircle
//import androidx.compose.material.icons.filled.Email
//import androidx.compose.material.icons.filled.Lock
//import androidx.compose.material.icons.filled.Visibility
//import androidx.compose.material.icons.filled.VisibilityOff
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.text.input.VisualTransformation
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.compose.ui.draw.clip
//import androidx.navigation.NavController
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun SignUpScreen(
//    navController: NavController
//) {
//    val blue = Color(0xFF1565C0)
//    val midBlue = Color(0xFF1976D2)
//
//    var name by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var passwordVisible by remember { mutableStateOf(false) }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFFF3F5F9))
//    ) {
//        // Card for the Sign Up Form
//        Card(
//            shape = RoundedCornerShape(28.dp),
//            elevation = CardDefaults.cardElevation(6.dp),
//            colors = CardDefaults.cardColors(containerColor = Color.White),
//            modifier = Modifier
//                .fillMaxWidth()
//                .fillMaxHeight(0.93f)
//                .align(Alignment.Center)
//                .padding(horizontal = 10.dp)
//        ) {
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(horizontal = 28.dp, vertical = 18.dp),
//                horizontalAlignment = Alignment.CenterHorizontally,
//                verticalArrangement = Arrangement.SpaceBetween
//            ) {
//                // Logo
//                Box(
//                    modifier = Modifier
//                        .size(74.dp),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text("J", color = blue, fontWeight = FontWeight.Black, fontSize = 34.sp)
//                }
//                Spacer(Modifier.height(8.dp))
//
//                // Title and subtitle
//                Text(
//                    text = "Sign Up Now",
//                    fontWeight = FontWeight.Black,
//                    fontSize = 28.sp,
//                    color = Color.Black
//                )
//                Spacer(Modifier.height(4.dp))
//                Text(
//                    text = "Please fill the details and create account",
//                    color = Color.Gray,
//                    fontSize = 16.sp
//                )
//
//                Spacer(Modifier.height(16.dp))
//
//                // Name
//                OutlinedTextField(
//                    value = name,
//                    onValueChange = { name = it },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth(),
//                    leadingIcon = {
//                        Icon(Icons.Default.AccountCircle, contentDescription = "Name Icon", tint = blue)
//                    },
//                    placeholder = { Text("Fullname") },
//                    shape = RoundedCornerShape(14.dp),
//                )
//                Spacer(Modifier.height(12.dp))
//
//                // Email
//                OutlinedTextField(
//                    value = email,
//                    onValueChange = { email = it },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth(),
//                    leadingIcon = {
//                        Icon(Icons.Default.Email, contentDescription = "Email Icon", tint = blue)
//                    },
//                    placeholder = { Text("Email") },
//                    shape = RoundedCornerShape(14.dp),
//                    // keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
//                )
//                Spacer(Modifier.height(12.dp))
//
//                // Password
//                OutlinedTextField(
//                    value = password,
//                    onValueChange = { password = it },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth(),
//                    leadingIcon = {
//                        Icon(Icons.Default.Lock, contentDescription = "Password Icon", tint = blue)
//                    },
//                    trailingIcon = {
//                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
//                            Icon(
//                                if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
//                                contentDescription = if (passwordVisible) "Hide" else "Show",
//                                tint = blue
//                            )
//                        }
//                    },
//                    placeholder = { Text("Password") },
//                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
//                    shape = RoundedCornerShape(14.dp),
//                    // keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
//                )
//                Spacer(Modifier.height(6.dp))
//                Text(
//                    "Password must be at least 8 characters",
//                    color = Color.Gray,
//                    fontSize = 13.sp,
//                    modifier = Modifier.align(Alignment.Start)
//                )
//
//                Spacer(Modifier.height(16.dp))
//
//                Button(
//                    onClick = { navController.navigate("MainPage") },
//                    colors = ButtonDefaults.buttonColors(containerColor = midBlue),
//                    shape = RoundedCornerShape(16.dp),
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .height(52.dp)
//                ) {
//                    Text("Sign Up", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
//                }
//                Spacer(Modifier.height(6.dp))
//
//                Row(
//                    Modifier.fillMaxWidth(),
//                    horizontalArrangement = Arrangement.Center,
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Text(
//                        "Already have an account? ",
//                        color = Color.Gray,
//                        fontSize = 14.sp
//                    )
//                    TextButton(onClick = {}) {
//                        Text("Log In", color = midBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
//                    }
//                }
//
//                Row(
//                    Modifier
//                        .fillMaxWidth()
//                        .padding(vertical = 12.dp),
//                    horizontalArrangement = Arrangement.Center
//                ) {
//                    Text("Or connect with", color = Color.Gray, fontSize = 15.sp)
//                }
//
//                Row(
//                    horizontalArrangement = Arrangement.SpaceEvenly,
//                    verticalAlignment = Alignment.CenterVertically,
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    // Facebook
//                    IconButton(
//                        onClick = { },
//                        modifier = Modifier.size(48.dp)
//                    ) {
//                        Image(
//                            painter = painterResource(id = R.drawable.google), // Add facebook.png in drawable
//                            contentDescription = "Facebook",
//                            modifier = Modifier
//                                .size(40.dp)
//                                .clip(CircleShape)
//                        )
//                    }
//                    // Twitter
//                    IconButton(
//                        onClick = { },
//                        modifier = Modifier.size(48.dp)
//                    ) {
//                        Image(
//                            painter = painterResource(id = R.drawable.facebook), // Add twitter.png in drawable
//                            contentDescription = "Twitter",
//                            modifier = Modifier
//                                .size(40.dp)
//                                .clip(CircleShape)
//                        )
//                    }
//                    // Google
//                    IconButton(
//                        onClick = { },
//                        modifier = Modifier.size(48.dp)
//                    ) {
//                        Image(
//                            painter = painterResource(id = R.drawable.twitter), // Add google.png in drawable
//                            contentDescription = "Google",
//                            modifier = Modifier
//                                .size(40.dp)
//                                .clip(CircleShape)
//                        )
//                    }
//                }
//            }
//        }
//    }
//}
//
package com.example.jaldrishti

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    navController: NavController , authViewModel: AuthViewModel
) {
    val blue = Color(0xFF1565C0)
    val midBlue = Color(0xFF1976D2)

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var context = LocalContext.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F5F9))
    ) {
        // Card for the Sign Up Form
        Card(
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.93f)
                .align(Alignment.Center)
                .padding(horizontal = 10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                Box(
                    modifier = Modifier.size(104.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.abhi),
                        contentDescription = "App Logo",
                        modifier = Modifier.size(114.dp)
                    )
                }
                Spacer(Modifier.height(8.dp))

                // Title and subtitle
                Text(
                    text = "Sign Up Now",
                    fontWeight = FontWeight.Black,
                    fontSize = 28.sp,
                    color = Color.Black
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Please fill the details and create account",
                    color = Color.Gray,
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(16.dp))

                // Name
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Name Icon", tint = blue)
                    },
                    placeholder = { Text("Fullname") },
                    shape = RoundedCornerShape(14.dp),
                )
                Spacer(Modifier.height(12.dp))

                // Email
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(Icons.Default.Email, contentDescription = "Email Icon", tint = blue)
                    },
                    placeholder = { Text("Email") },
                    shape = RoundedCornerShape(14.dp),
                )
                Spacer(Modifier.height(12.dp))

                // Password
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = {
                        Icon(Icons.Default.Lock, contentDescription = "Password Icon", tint = blue)
                    },
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = if (passwordVisible) "Hide" else "Show",
                                tint = blue
                            )
                        }
                    },
                    placeholder = { Text("Password") },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    shape = RoundedCornerShape(14.dp),
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Password must be at least 8 characters",
                    color = Color.Gray,
                    fontSize = 13.sp,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = { authViewModel.signup(
                        email = email,
                        name = name,
                        password = password
                    ) { success, errorMessage ->
                        if (success) {

                            navController.navigate("MainPage"){
                                popUpTo(0){inclusive = true}
                            }
                        } else {
                            AppUtil.showtoast(context, errorMessage ?: "Something went wrong")
                        }
                    } },
                    colors = ButtonDefaults.buttonColors(containerColor = midBlue),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Text("Sign Up", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
                Spacer(Modifier.height(6.dp))

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Already have an account? ",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                    TextButton(onClick = {navController.navigate("LoginScreenPage")}) {
                        Text("Log In", color = midBlue, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }

                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text("Or connect with", color = Color.Gray, fontSize = 15.sp)
                }

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Facebook
                    IconButton(
                        onClick = { },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.google),
                            contentDescription = "Facebook",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                    }
                    // Twitter
                    IconButton(
                        onClick = { },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.facebook),
                            contentDescription = "Twitter",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                    }
                    // Google
                    IconButton(
                        onClick = { },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.twitter),
                            contentDescription = "Google",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                    }
                }
            }
        }
    }
}
