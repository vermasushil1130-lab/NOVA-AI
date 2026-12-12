# NOVA AI Architecture

Android app (Kotlin/Compose)
  -> BrainOrchestrator
  -> ModelRouter
      -> LocalModelProvider (llama.cpp integration point)
      -> CloudModelProvider (OpenAI-compatible backend integration point)
  -> MemoryRepository
  -> AgentPlanner
  -> ActionApprovalGate
  -> Voice interfaces

Backend (FastAPI)
  -> /health
  -> /v1/chat
  -> provider adapter seam

## Design rules
1. Provider-independent orchestration; model providers are replaceable.
2. Local-first fallback when a local model is installed and loaded.
3. No API secrets embedded in the APK.
4. User approval required for sensitive actions.
5. Self-improvement proposes changes in isolated branches; it never silently replaces production code.
