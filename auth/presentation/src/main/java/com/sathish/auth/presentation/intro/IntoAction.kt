package com.sathish.auth.presentation.intro

sealed interface IntoAction {
	data object OnSignInClick : IntoAction
	data object OnSignUpClick : IntoAction
}