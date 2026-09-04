# SIH Smart Scrap & E-Waste Valuation System (Fullstack Monorepo)

An AI-driven circular economy platform built for the **Smart India Hackathon (SIH)**. The system empowers scrap collectors, informal kabadiwalas, and authorized recyclers with offline AI computer vision grading, vernacular voice-driven spot pricing (Hindi & Marathi), and geospatial recycler mapping under CPCB/SPCB mandates.

---

## Repository Structure

```
sih-fullstack/
├── backend/                  # FastAPI Python backend & AI Vision training
│   ├── app/
│   │   ├── api/              # Auth, Pricing, Rates, Recyclers, Transactions, Vision, Voice
│   │   ├── models/           # SQLAlchemy database schemas
│   │   ├── schemas/          # Pydantic v2 data models
│   │   ├── services/         # Haversine locator, valuation math, vernacular engine
│   │   ├── config.py         # App configurations & Firebase Admin SDK
│   │   ├── database.py       # SQLite connection engine
│   │   └── main.py           # FastAPI entrypoint
│   ├── model_training/       # MobileNetV3 TFLite vision pipeline training
│   ├── tests/                # Automated pytest suite
│   ├── requirements.txt      # Python dependencies
│   ├── seed_data.py          # Database seeder with CPCB recyclers and scrap rates
│   └── run.py                # Server launcher
│
├── frontend/                 # Native Android App (Kotlin + Jetpack Compose)
│   ├── app/src/main/java/com/example/sihscrap/
│   │   ├── api/              # Retrofit REST client (BackendApi.kt)
│   │   ├── ui/screens/       # Compose UI: Dashboard, Camera, Valuation, Voice, Locator
│   │   ├── voice/            # Vernacular Voice Engine (Hindi/Marathi normalization)
│   │   └── MainActivity.kt   # Navigation host & runtime permissions
│   ├── release/              # Pre-compiled standalone APK (app-debug.apk)
│   ├── build.gradle.kts      # Gradle configuration (minSdk 24, targetSdk 34)
│   └── gradle/               # Gradle wrapper
│
├── sih_conversation_summary.md # System architecture & session log
└── README.md                 # Fullstack documentation
```

---

## 1. Quick Start: Backend

### Prerequisites
- Python 3.10+
- Virtual environment recommended

### Installation & Execution
```powershell
cd backend
python -m venv .venv
.venv\Scripts\activate
pip install -r requirements.txt

# Seed the database with official CPCB/SPCB recyclers and scrap rates
python seed_data.py

# Launch the FastAPI server (default: http://localhost:8000)
python run.py
```

- **Interactive Swagger Docs**: `http://localhost:8000/docs`
- **ReDoc Documentation**: `http://localhost:8000/redoc`
- **Run Tests**: `pytest`

---

## 2. Quick Start: Frontend (Android)

### Option A: Install Standalone APK (Instant Testing)
A compiled debug APK is included in [`frontend/release/app-debug.apk`](frontend/release/app-debug.apk).
1. Transfer `app-debug.apk` to any Android device (Android 7.0+ / API 24+).
2. Enable *"Install unknown apps"* in device settings and tap to install.

### Option B: Build from Source
- Open the `frontend/` folder in **Android Studio Hedgehog / Iguana / Jellyfish**.
- Sync Gradle dependencies.
- Ensure the backend is reachable:
  - For Android Emulator: `http://10.0.2.2:8000` (pre-configured in `BackendApi.kt`).
  - For Physical Device over Wi-Fi: Update the base URL in `BackendApi.kt` to your PC's local IP (e.g. `http://192.168.x.x:8000`).
- Click **Run 'app'** or execute:
  ```powershell
  cd frontend
  .\gradlew assembleDebug
  ```

---

## Key Features

1. **Vernacular Voice Engine (Hindi & Marathi)**:
   - Natural spoken number normalization (*dedh*, *paav*, *adhich*, *shambhar*).
   - Slang recognition (*lokhand*, *bhangar*, *raddi*, *patra*).
   - Offline intent detection and audio decoding.

2. **Offline AI Computer Vision**:
   - MobileNetV3 quantized TFLite inference.
   - Rust/oxidation percentage calculation using HSV spectrometry and edge density analysis.

3. **CPCB/SPCB Recycler Registry & Geospatial Locator**:
   - Real-time Haversine distance calculations to certified e-waste and scrap recyclers across India.
   - Transit estimates and direct Google Maps navigation links.

4. **Dynamic Valuation Engine**:
   - Two-tier scrap taxonomy (Ferrous, Non-Ferrous, E-Waste, Hazmat, Plastics, Paper).
   - Yield calculations for precious metals (Gold, Silver, Palladium recovery) with market deductions.
