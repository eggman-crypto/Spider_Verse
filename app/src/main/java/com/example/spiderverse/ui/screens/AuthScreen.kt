package com.example.spiderverse.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.ui.components.AppTopBar

@Composable
fun AuthScreen(
    hasGuestSession: Boolean,
    busy: Boolean,
    error: Int?,
    onClearError: () -> Unit,
    onSubmit: (String, String, Boolean) -> Unit,
    onGuest: () -> Unit
) {
    var create by rememberSaveable { mutableStateOf(false) }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember(create) { mutableStateOf("") }
    val mismatch = create && password != confirmation
    val action = if (create) R.string.create_profile else R.string.sign_in
    BackHandler(enabled = busy) {}
    Column(Modifier.fillMaxSize()) {
        AppTopBar(
            title = stringResource(R.string.app_name),
            onBack = if (hasGuestSession && !busy) onGuest else null
        )
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(stringResource(action), style = MaterialTheme.typography.headlineMedium)
            Text(stringResource(R.string.local_profile_description), style = MaterialTheme.typography.bodyLarge)
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; onClearError() },
                label = { Text(stringResource(R.string.email)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                enabled = !busy,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; onClearError() },
                label = { Text(stringResource(R.string.password)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                enabled = !busy,
                modifier = Modifier.fillMaxWidth()
            )
            if (create) {
                OutlinedTextField(
                    value = confirmation,
                    onValueChange = { confirmation = it; onClearError() },
                    label = { Text(stringResource(R.string.confirm_password)) },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    enabled = !busy,
                    isError = confirmation.isNotEmpty() && mismatch,
                    modifier = Modifier.fillMaxWidth()
                )
                if (confirmation.isNotEmpty() && mismatch) {
                    Text(stringResource(R.string.password_mismatch), color = MaterialTheme.colorScheme.error)
                }
            }
            if (error != null) {
                Text(stringResource(error), color = MaterialTheme.colorScheme.error)
            }
            Button(onClick = { onSubmit(email, password, create) }, enabled = !busy && (!create || (confirmation.isNotEmpty() && !mismatch)), modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(if (busy) R.string.please_wait else action))
            }
            TextButton(
                onClick = { create = !create; password = ""; onClearError() },
                enabled = !busy,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(if (create) R.string.have_profile else R.string.create_profile))
            }
            TextButton(onClick = onGuest, enabled = !busy, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.continue_as_guest))
            }
        }
    }
}
