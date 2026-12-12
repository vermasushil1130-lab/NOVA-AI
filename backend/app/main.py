from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="NOVA AI Backend", version="1.0.0")

class ChatRequest(BaseModel):
    message: str
    provider: str = "unconfigured"

@app.get("/health")
def health():
    return {"status": "ok", "service": "nova-backend"}

@app.post("/v1/chat")
def chat(request: ChatRequest):
    # Deliberately no fake model response. Connect a real provider adapter here.
    return {
        "status": "provider_not_configured",
        "message": "NOVA backend is running. Configure a real local or cloud model provider.",
        "requested_provider": request.provider
    }
