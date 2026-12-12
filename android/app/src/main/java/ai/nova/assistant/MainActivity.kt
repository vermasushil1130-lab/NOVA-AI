package ai.nova.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaApp() }
    }
}

@Composable
fun NovaApp() {
    MaterialTheme(colorScheme = darkColorScheme()) {
        var message by remember { mutableStateOf("") }
        var reply by remember { mutableStateOf("NOVA AI is ready. Connect a model provider to begin.") }
        Surface(Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("NOVA AI", style = MaterialTheme.typography.headlineLarge)
                Text("Independent Hybrid AI Assistant")
                Text(reply, modifier = Modifier.weight(1f).fillMaxWidth())
                OutlinedTextField(
                    value = message, onValueChange = { message = it },
                    modifier = Modifier.fillMaxWidth(), label = { Text("Message NOVA") }
                )
                Button(onClick = {
                    reply = if (message.isBlank()) "Type a message first."
                    else "Starter UI received: $message\nConnect BrainOrchestrator to enable real AI responses."
                    message = ""
                }, modifier = Modifier.fillMaxWidth()) { Text("Send") }
            }
        }
    }
}
