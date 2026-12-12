package ai.nova.assistant.brain

class ModelRouter(
    private val local: LLMProvider,
    private val cloud: LLMProvider
) {
    suspend fun select(preferOffline: Boolean): LLMProvider {
        val first = if (preferOffline) local else cloud
        val second = if (preferOffline) cloud else local
        return when {
            first.isAvailable() -> first
            second.isAvailable() -> second
            else -> error("No AI provider is configured and available.")
        }
    }
}
