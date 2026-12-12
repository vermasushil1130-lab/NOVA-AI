package ai.nova.assistant.brain

class BrainOrchestrator(private val router: ModelRouter) {
    suspend fun reply(input: String, preferOffline: Boolean = true): ModelReply {
        require(input.isNotBlank()) { "Message cannot be empty." }
        val provider = router.select(preferOffline)
        return provider.generate(listOf(ChatMessage("user", input)))
    }
}
