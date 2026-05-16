package com.example.skillexchange.utils

import android.app.Activity
import com.example.skillexchange.viewmodel.AuthViewModel
import com.example.skillexchange.viewmodel.AuthState
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import java.util.concurrent.TimeUnit

class PhoneAuthHelper(private val activity: Activity, private val viewModel: AuthViewModel) {
    private var verificationId: String? = null

    private val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
        override fun onVerificationCompleted(credential: PhoneAuthCredential) {
            signInWithPhoneAuthCredential(credential)
        }

        override fun onVerificationFailed(e: FirebaseException) {
            viewModel.setAuthState(AuthState.Error(e.message ?: "Verification failed"))
        }

        override fun onCodeSent(
            verificationId: String,
            token: PhoneAuthProvider.ForceResendingToken
        ) {
            this@PhoneAuthHelper.verificationId = verificationId
            viewModel.setAuthState(AuthState.CodeSent)
        }
    }

    fun sendOtp(phoneNumber: String) {
        viewModel.setAuthState(AuthState.Loading)
        val options = PhoneAuthOptions.newBuilder(FirebaseAuth.getInstance())
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    fun verifyCode(code: String) {
        verificationId?.let {
            val credential = PhoneAuthProvider.getCredential(it, code)
            signInWithPhoneAuthCredential(credential)
        } ?: run {
            viewModel.setAuthState(AuthState.Error("Verification ID is null"))
        }
    }

    private fun signInWithPhoneAuthCredential(credential: PhoneAuthCredential) {
        viewModel.setAuthState(AuthState.Loading)
        FirebaseAuth.getInstance().signInWithCredential(credential)
            .addOnCompleteListener(activity) { task ->
                if (task.isSuccessful) {
                    val user = task.result?.user
                    viewModel.setAuthState(AuthState.Success(user?.uid ?: ""))
                } else {
                    viewModel.setAuthState(AuthState.Error(task.exception?.message ?: "Sign in failed"))
                }
            }
    }
}
