package com.sathish.runtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sathish.auth.presentation.intro.IntroScreenRoot
import com.sathish.core.presentation.designsystem.RunTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RunTrackerTheme {
                IntroScreenRoot(
                    onSignInClick = {},
                    onSignUpClick = {}
                )
            }
        }
    }
}
