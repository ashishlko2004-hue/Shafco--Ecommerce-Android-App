package com.example.shafco.ui.theme.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AllDoneScreen(onClose: () -> Unit = {}, onGoToHomepage: () -> Unit = {}) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White // Background white for full screen
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1f))
            // --- 2. Red Check Circle ---

            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                color = Color.Red
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(60.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(5.dp))

            // --- 3. Title ---
            Text(
                text = "All Done !",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- 4. Sub-text (Single line) ---
            Text(
                text = "Your password has been successfully changed.",
                fontSize = 13.sp, // Slightly reduced to ensure it fits in one line
                color = Color.Gray,
                textAlign = TextAlign.Center,
                maxLines = 1,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.weight(1.5f))

            Button(
                onClick = onGoToHomepage,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, Color(0xFF2196F3)) // Blue border as per image
            ) {
                Text(
                    text = "Go to Homepage",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(150.dp))
        }
    }
}
