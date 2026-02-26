package com.example.bussiness_card

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bussiness_card.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCard()
        }
    }
}

@Composable
fun BusinessCard() {
    // Box allows elements to overlap (stacking the background first)
    Box(modifier = Modifier.fillMaxSize()) {

        // 1. BACKGROUND IMAGE
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop // This stretches the image to fill the screen
        )

        // 2. FOREGROUND CONTENT
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ProfileSection()
            Spacer(modifier = Modifier.height(40.dp))
            ContactSection()
        }
    }
}

@Composable
fun ProfileSection() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        // PROFILE PICTURE (Placeholder)
        // Change 'ic_launcher_foreground' to your new image name once uploaded
        Image(
            painter = painterResource(id = R.drawable.profile1),
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White, CircleShape)
                .background(Color.DarkGray.copy(alpha = 0.5f)) // Makes the placeholder visible
        )

        Text(
            text = "Ruthvik R",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            text = "Android Developer and Singer",
            fontSize = 18.sp,
            color = Color(0xFF3ddc84)
        )
    }
}

@Composable
fun ContactSection() {
    // Adding a small background tint to make text readable over the background image
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(Color.Black.copy(alpha = 0.3f), shape = CircleShape)
            .padding(16.dp)
    ) {
        Text("📞 +91 7892403414", color = Color.White)
        Text("📧 ruthvikr2004@gmail.com", color = Color.White)
        Text("🌐 http://www.youtube.com/@ruthviksmusicalchannel7633", color = Color.White)
    }
}

// --- PREVIEW SECTION ---
// This allows you to see the design in the "Design" tab of Android Studio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BusinessCardPreview() {
    BusinessCard()
}