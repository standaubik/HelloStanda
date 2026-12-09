package cz.ubik.hello

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource

import hellostanda.shared.generated.resources.Res
import hellostanda.shared.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by rememberSaveable { mutableStateOf(false) }
        var text by rememberSaveable { mutableStateOf("") }
        var showGreetingDialog by rememberSaveable { mutableStateOf(false) }
        // DOČASNÁ DIAGNOSTIKA: dialog se na iOS nezavírá
        var okClicks by remember { mutableStateOf(0) }
        var dismissRequests by remember { mutableStateOf(0) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TextField(
                value = text,
                onValueChange = { novyText -> text = novyText },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words
                ),
                label = { Text("Zadejte jméno") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    errorContainerColor = Color.Transparent,
                ),
                placeholder = { Text("Jan Novák") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { showGreetingDialog = true },
                    enabled = text.isNotBlank(),
                ) {
                    Text("Pozdrav")
                }
                Button(onClick = { showContent = !showContent }) {
                    Text("Ukaž verzi")
                }
            }
            Text("[diag] dialog=$showGreetingDialog OK=$okClicks mimo=$dismissRequests") // DOČASNÁ DIAGNOSTIKA
            if (showGreetingDialog) {
                AlertDialog(
                    onDismissRequest = { dismissRequests++; showGreetingDialog = false },
                    title = { Text("Pozdrav") },
                    text = { Text("Ahoj, ${text.trim()}!\n[diag] OK=$okClicks mimo=$dismissRequests") },
                    confirmButton = {
                        TextButton(onClick = { okClicks++; showGreetingDialog = false }) {
                            Text("OK")
                        }
                    },
                )
            }
            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text(greeting)
                }
            }
        }
    }
}
