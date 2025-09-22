package com.example.jaldrishti


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RainwaterFeasibilityScreen() {
    val background = Color(0xFFE3F6FD)
    val cardBg = Color.White
    val accent = Color(0xFF52CCC4)
    var fullName by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var dwellers by remember { mutableStateOf("") }
    var roofArea by remember { mutableStateOf("") }
    var openSpace by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = background) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(18.dp)
        ) {
            Spacer(Modifier.height(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Home, contentDescription = "Logo", tint = accent, modifier = Modifier.size(38.dp))
                Spacer(Modifier.width(10.dp))
                Text(
                    "Rainwater Harvesting Feasibility",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = accent
                )
            }

            Spacer(Modifier.height(10.dp))

            Card(
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = cardBg),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "Enter your details to estimate the feasibility of rooftop rainwater harvesting & artificial recharge at your location.",
                        color = Color(0xFF5082AF),
                        fontSize = 15.sp
                    )

                    Spacer(Modifier.height(18.dp))

                    Text("Personal Information", fontWeight = FontWeight.Bold, color = accent)
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = fullName, onValueChange = { fullName = it }, label = { Text("Full Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = location, onValueChange = { location = it }, label = { Text("Location") },
                        leadingIcon = { Icon(Icons.Default.Place, contentDescription = null, tint = accent) },
                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
                    )
                    OutlinedTextField(
                        value = dwellers, onValueChange = { dwellers = it }, label = { Text("No. of Dwellers") },
                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
                    )

                    Spacer(Modifier.height(18.dp))

                    Text("Property Information", fontWeight = FontWeight.Bold, color = accent)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = roofArea, onValueChange = { roofArea = it }, label = { Text("Roof Area (sq.ft)") },
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = { /* TODO: calculate using AI */ },
                            colors = ButtonDefaults.buttonColors(containerColor = accent),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text("Calculate using AR", color = Color.White, fontSize = 13.sp)
                        }
                    }
                    OutlinedTextField(
                        value = openSpace, onValueChange = { openSpace = it }, label = { Text("Available Open Space (include garden, yard, etc.)") },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                    )
                }
            }

            Spacer(Modifier.height(14.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {  },
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.padding(end = 5.dp)
                ) {
                    Text("Calculate Feasibility", color = Color.White)
                }
                OutlinedButton(
                    onClick = {
                        fullName = ""; location = ""; dwellers = ""; roofArea = ""; openSpace = ""
                    },
                    shape = MaterialTheme.shapes.medium,
                    border = ButtonDefaults.outlinedButtonBorder,
                    modifier = Modifier.padding(start = 5.dp)
                ) {
                    Text("Reset form", color = accent)
                }
            }
        }
    }
}
