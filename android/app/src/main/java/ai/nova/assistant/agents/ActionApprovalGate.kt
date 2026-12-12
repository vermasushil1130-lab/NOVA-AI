package ai.nova.assistant.agents

enum class RiskLevel { LOW, MEDIUM, HIGH }

data class ProposedAction(
    val id: String,
    val description: String,
    val risk: RiskLevel
)

/** No device action should execute until the UI receives explicit user approval. */
class ActionApprovalGate {
    fun requiresConfirmation(action: ProposedAction): Boolean =
        action.risk != RiskLevel.LOW
}
