package ai.nova.assistant.brain

data class ChatMessage(val role: String, val content: String)
data class ModelReply(val text: String, val provider: String)

interface LLMProvider {
    val id: String
    suspend fun isAvailable(): Boolean
    suspend fun generate(messages: List<ChatMessage>): ModelReply
}

/** Integration seam: connect a real llama.cpp Android runtime here. */
class LocalModelProvider : LLMProvider {
    override val id = "local-llama-cpp"
    override suspend fun isAvailable() = false
    override suspend fun generate(messages: List<ChatMessage>) =
        error("Local model runtime is not configured. Add a compatible llama.cpp Android integration.")
}

/** Cloud calls should go through an authenticated backend; never embed API keys in the APK. */
class BackendModelProvider : LLMProvider {
    override val id = "nova-backend"
    override suspend fun isAvailable() = false
    override suspend fun generate(messages: List<ChatMessage>) =
        error("Backend URL/authentication is not configured.")
}
