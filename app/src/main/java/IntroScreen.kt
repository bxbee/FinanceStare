package com.Activites.IntroActivity.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun IntroScreen(
    onStartClick: () -> Unit = {}
) {
    ConstraintLayout(
        modifier = Modifier.fillMaxSize()
    ) {
        val (image, btn, title) = createRefs()

        Image(
            painter = painterResource(id = R.drawable.intro_pic),
            contentDescription = "Intro picture",
            modifier = Modifier,
            contentScale = ContentScale.Crop
        )
    }
}