# BillDecorTest

BillDecoder B2C MVP — Presentation UI prototype in Android + Jetpack Compose.

## Current screens
- Welcome / Registration
- Home
- My Bills
- Disputes
- Scan Bill
- Result
- Profile

The UI is implemented from the provided reference screenshots. The current Scan actions use demo navigation to Result; no fake AI analysis or fake backend response is claimed.

## Architecture direction
Presentation -> Domain -> Data -> Supabase

MVI types remain separated into `data class` state models and `sealed interface` intents/effects.

The layering mirrors the DailyQuiz2 reference project:
- `connect_api_Retrofit` — Retrofit API contract + DTOs (currently empty, no backend yet)
- `data.datasource` / `data.data_repository` — data sources & repository implementations (currently empty stubs)
- `domain.models_domain` / `domain.repository` / `domain.use_case` — domain contracts (currently empty stubs)
- `mapper_data` — DTO -> domain mappers (currently empty stub)
- `ui.presentation.<Feature>` — Hilt `ViewModel` + `State`/`Intent`/`Effect` per screen (Home, My Bills, Disputes, Profile, Scan wired; Result/Welcome are stateless display screens)
- `NetworkModule.kt` / `DataStoreModule.kt` — Hilt DI modules for Retrofit and DataStore, ready to be used once domain/data are implemented

Domain and data layers are intentionally left empty until a real backend/Supabase integration exists. Screens currently source their state from mock data inside each `ViewModel`.

## Build
Open the `BillDecorTest` folder in Android Studio and run the `app` configuration.
