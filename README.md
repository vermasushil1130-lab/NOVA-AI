# NOVA AI v1.0 — Starter Project

This ZIP is a runnable project foundation, not a finished all-features APK.

## Included
- Android Kotlin + Jetpack Compose starter
- Clean modular package structure
- Local/cloud provider interfaces and model router skeleton
- Room-ready memory repository contract (Room dependencies are declared)
- FastAPI backend with health/chat endpoints and provider adapter placeholder
- Safe agent/action approval contracts
- GitHub Actions Android build workflow
- Setup and implementation roadmap

## Not bundled
Large GGUF/ONNX/TTS model weights, API credentials, Android SDK, Gradle caches, and proprietary provider services.
Model weights are large, separately licensed assets and should be downloaded from their official sources after checking licenses and device compatibility.

## Build Android
Open `android/` in Android Studio, let Gradle sync, then run the `app` configuration.
The project uses a standard Gradle wrapper configuration; if wrapper JAR is absent in your environment, generate it with `gradle wrapper`.

## Run backend
```bash
cd backend
python -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
uvicorn app.main:app --host 127.0.0.1 --port 8000
```

## Important
The included provider implementations are safe scaffolding. Before calling this a complete AI assistant, implement and test actual model inference, speech models, Android AccessibilityService, encrypted secret storage, and all requested agent workflows. The app does not silently execute device actions.
