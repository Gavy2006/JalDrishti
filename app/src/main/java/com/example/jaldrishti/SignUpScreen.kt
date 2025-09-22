package com.example.jaldrishti

import android.widget.Button
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignUpScreen() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var termsAgreed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 24.dp, end = 24.dp, top = 34.dp),
        horizontalAlignment = Alignment.Start
    ) {

        TextButton(
            onClick = { /* Back navigation */ },
            contentPadding = PaddingValues(0.dp)
        ) {
            Text("<-  Back", color = Color.Gray, fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(40.dp))

        // Title
        Text(
            text = "Sign up",
            fontSize = 38.sp,
            color = Color(0xFF1976D2),
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Subtitle
        Text(
            text = "Please create a new account",
            fontSize = 20.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(37.dp))

        // Name field
        Text(
            text = "Name",
            fontSize = 14.sp,
            color = Color.Gray
        )
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp),
            placeholder = { Text("Enter your Name...") },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(17.dp))

        // Email field
        Text(
            text = "Email",
            fontSize = 14.sp,
            color = Color.Gray
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp),
            placeholder = { Text("Enter your Email...") },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(17.dp))

        // Password field (no eye icon)
        Text(
            text = "Password",
            fontSize = 14.sp,
            color = Color.Gray
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp),
            placeholder = { Text("") },
            singleLine = true
        )
        Spacer(modifier = Modifier.height(25.dp))

        // Terms and policy agreement
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = termsAgreed,
                onCheckedChange = { termsAgreed = it }
            )
            Text(
                text = "Agree the terms of use and privacy policy",
                fontSize = 14.sp
            )
        }
        Spacer(modifier = Modifier.height(25.dp))

        // Sign up button
        Button(
            onClick = { /* Handle sign up */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            enabled = termsAgreed,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
        ) {
            Text("Sign up", color = Color.White, fontSize = 16.sp)
        }
    }
}