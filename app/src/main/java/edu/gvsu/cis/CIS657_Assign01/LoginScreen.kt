package edu.gvsu.cis.CIS657_Assign01

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.gvsu.cis.CIS657_Assign01.ui.theme.JetpackComposeIntroductionTheme

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier
) {
    val userName = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(90.dp))

        Text(
            text = "Welcome",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(20.dp))

//        normal
        OutlinedTextField(
            value = userName.value,
            onValueChange = { userName.value = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Username") }
        )

        Spacer(Modifier.height(12.dp))

//        secured
        OutlinedTextField(
            value = password.value,
            onValueChange = { password.value = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )


        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val canSignIn = userName.value.isNotBlank() && password.value.isNotBlank()

            Button(
                onClick = { /* TODO: sign in */ },
                enabled = canSignIn
            ) {
                Text("Signin")
            }

            Button(
                onClick = { /* TODO: sign up */ }
            ) {
                Text("Signup")
            }
        }

        Spacer(Modifier.weight(1f))

        Text(
            text = "Designed by Hoan Lam",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(18.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    JetpackComposeIntroductionTheme {
        LoginScreen()
    }
}
