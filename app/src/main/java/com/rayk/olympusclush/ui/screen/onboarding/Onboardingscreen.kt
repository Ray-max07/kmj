package com.rayk.olympusclush.ui.screen.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.navigation.NavHostController
import com.rayk.olympusclush.R
import com.rayk.olympusclush.ui.components.LottieAnimationWidget

import com.rayk.olympusclush.ui.navigation.ROUTES




@Composable
fun OnboardingScreen(navController: NavHostController){

Row(
    modifier = Modifier
        .padding(top = 540.dp, end = 150.dp)
) { LottieAnimationWidget(R.raw.multishapeloader, 300.dp)}
    Row(
        modifier = Modifier
            .padding(bottom = 540.dp, start = 150.dp)){
    LottieAnimationWidget(R.raw.openingloader, 300.dp)}
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {
        OutlinedButton(onClick = { navController.navigate(ROUTES.Login.name)}) {
            Text(text ="CLICK TO PROCEED")
        }
    }
}