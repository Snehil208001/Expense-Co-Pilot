package com.example.expenseco_pilot.mainui.splashscreen.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.expenseco_pilot.R
// --- IMPORT THE NEW COLOR ---
import com.example.expenseco_pilot.ui.theme.ExpenseCoPilotTheme
import com.example.expenseco_pilot.ui.theme.SplashTeal
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onTimeout: () -> Unit
) {
    // Navigate after a delay
    LaunchedEffect(Unit) {
        delay(2000L) // 2-second delay
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            // --- USE THE NEW TEAL COLOR ---
            .background(SplashTeal),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(id = R.string.app_name), // "Expense Co-Pilot"
            // --- STYLE THE TEXT LIKE THE "mono" IMAGE ---
            style = MaterialTheme.typography.displaySmall.copy(
                color = Color.White,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.1.sp // Adds a slight modern spacing
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    ExpenseCoPilotTheme {
        SplashScreen(onTimeout = {})
    }
}