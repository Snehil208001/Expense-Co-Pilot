package com.example.expenseco_pilot.mainui.onboardingscreen.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expenseco_pilot.R
import com.example.expenseco_pilot.ui.theme.ExpenseCoPilotTheme
// Import the colors
import com.example.expenseco_pilot.ui.theme.OnboardingBackground
import com.example.expenseco_pilot.ui.theme.OnboardingButton
import com.example.expenseco_pilot.ui.theme.SplashTeal

@Composable
fun OnboardingScreen(
    onGetStartedClick: () -> Unit
    // --- onLoginClick parameter removed ---
) {
    Scaffold(
        containerColor = OnboardingBackground
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- Illustration ---
            Image(
                painter = painterResource(id = R.drawable.onboarding_illustration),
                contentDescription = "App Illustration",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentScale = ContentScale.Crop
            )

            // --- Content Section (Text and Buttons) ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // --- Headline Text ---
                Text(
                    text = "Spend Smarter\nSave More",
                    color = SplashTeal,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 40.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                // --- "Get Started" Button ---
                Button(
                    onClick = onGetStartedClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OnboardingButton,
                        contentColor = Color.White
                    )
                ) {
                    Text("Get Started", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                // --- "Log In" TextButton has been removed ---

                // Add a small spacer to maintain padding at the bottom
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OnboardingScreenPreview() {
    ExpenseCoPilotTheme {
        OnboardingScreen(
            onGetStartedClick = {}
        )
    }
}