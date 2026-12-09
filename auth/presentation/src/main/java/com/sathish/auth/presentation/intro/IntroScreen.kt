package com.sathish.auth.presentation.intro

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sathish.core.presentation.designsystem.LogoIcon
import com.sathish.core.presentation.designsystem.R
import com.sathish.core.presentation.designsystem.RunTrackerTheme
import com.sathish.core.presentation.designsystem.component.GradientBackground
import com.sathish.core.presentation.designsystem.component.RunTrackerActionButton
import com.sathish.core.presentation.designsystem.component.RunTrackerOutlinedActionButton

@Composable
fun IntroScreenRoot(
	onSignInClick: () -> Unit,
	onSignUpClick: () -> Unit
) {
	IntroScreen(
		onAction = { action ->
			when (action) {
				IntoAction.OnSignInClick -> onSignInClick()
				IntoAction.OnSignUpClick -> onSignUpClick()
			}
		}
	)
}

@Composable
fun IntroScreen(
	onAction: (IntoAction) -> Unit
) {
	GradientBackground {
		Box(
			modifier = Modifier
				.fillMaxWidth()
				.weight(1f),
			contentAlignment = Alignment.Center,
		){
			RunTrackerLogoVertical()

		}
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.padding(all = 16.dp)
				.padding(bottom = 48.dp),
		) {
			Text(
				text = stringResource(R.string.run_tracker_welcome),
				color = MaterialTheme.colorScheme.onBackground,
				modifier = Modifier,
				fontSize = 20.sp
			)
			Spacer(Modifier.height(8.dp))

			Text(
				text = stringResource(R.string.run_tracker_des),
				style = MaterialTheme.typography.bodySmall,
				fontSize = 14.sp,
				color = Color.Gray
			)

			Spacer(Modifier.height(32.dp))

			RunTrackerOutlinedActionButton(
				modifier = Modifier.fillMaxWidth(),
				text = stringResource(R.string.run_tracker_sign_in),
				isLoading = false,
				onClick = {
					onAction(IntoAction.OnSignUpClick)
				}
			)

			Spacer(modifier = Modifier.height(16.dp))
			RunTrackerActionButton(
				modifier = Modifier.fillMaxWidth(),
				text = stringResource(R.string.run_tracker_sign_up),
				isLoading = false,
				onClick = {
					onAction(IntoAction.OnSignInClick)
				},
			)
		}

	}
}

@Composable
private fun RunTrackerLogoVertical(
	modifier: Modifier = Modifier
) {
	Column(
		modifier = modifier,
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Icon(
			imageVector = LogoIcon,
			contentDescription = stringResource(R.string.logo_content_description),
			tint = MaterialTheme.colorScheme.onBackground
		)

		Spacer(modifier = Modifier.height(10.dp))
		Text(
			text = stringResource(R.string.run_tracker),
			fontSize = 12.sp,
			fontWeight = FontWeight.Medium,
			color = MaterialTheme.colorScheme.onBackground
		)
	}
}

@Preview
@Composable
private fun IntroScreenPreview() {
	RunTrackerTheme {
		IntroScreen(
			onAction = { }
		)
	}
}