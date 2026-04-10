package com.example.bottomnavjetpackcompapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ProfileScreen(id: Int, showDetails: Boolean, navigateToSettings: () -> Unit){

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFE8F5E9)).padding(top = 100.dp, start = 20.dp, end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,){
        Text(
            text = "Profile ID: $id",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 10.dp).fillMaxWidth()
        )
        Text(
            text = "Show Details: $showDetails",
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 20.dp).fillMaxWidth()
        )

        Button(onClick = { navigateToSettings() }) {
            Text(text = "Go to Settings")
        }

    }
}
