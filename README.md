# AUTO ELECTRIC PRO

Android-first offline automotive electrical reference and diagnostics assistant.

## Product goals
- Offline-first Android application.
- Vehicle catalogue keyed by make, model, model year, engine, ECU and configuration.
- Circuit catalogue with wiring diagrams, connector pinouts, wire colours, fuses, relays, grounds and test points where verified data is available.
- Local diagnostic procedures that work without network access.
- Optional GigaChat assistant through a secure HTTPS backend; never embed API secrets in the APK.
- Import of user-owned PDF/SVG/image technical documents.
- Versioned downloadable data packs for additional vehicles and diagrams.

## Data integrity and licensing
Do not scrape, redistribute or bundle copyrighted OEM material without permission or a suitable licence. Each imported or bundled diagram must carry source, applicable vehicle configuration, revision/date, verification status and usage rights. Unverified material must be clearly marked.

## Offline / online boundary
Vehicle catalogue, downloaded diagrams, search and diagnostic decision trees are offline. GigaChat and catalogue updates require an internet connection.

## Current focus: LADA / VAZ first\n\nInitial vehicle families: VAZ-2108/2109/21099, VAZ-2110/2111/2112, VAZ-2113/2114/2115, Priora 2170/2171/2172, Kalina 1117/1118/1119, Granta 2190 family, Largus and Niva. Every exact year/engine/ECU/equipment/harness revision is a separate configuration.\n\nThe 3D viewer prototype currently demonstrates touch orbit/zoom/pan and harness layer isolation using explicitly illustrative geometry. It is not a real vehicle CAD model and its sample wire routes/colours are not diagnostic data. Production 3D packages must use licensed vehicle geometry and verified harness routing. See `docs/3D_MODEL_SPEC.md`, `docs/ELECTRICAL_DATA_SPEC.md`, and `docs/RESEARCH_SOURCES.md`.\n\n## Planned implementation
- Android: Kotlin, Jetpack Compose, Room.
- Diagram viewer: local PDF/SVG/image assets with zoom and pan.
- Data packs: versioned manifest plus integrity checks.
- AI: server-side GigaChat proxy using the current official API endpoint. API credentials are server-side only.

## Safety
Electrical tests must include warnings for short circuits, airbags/SRS, hybrid/EV high voltage and ECU damage risks. Always verify the exact vehicle variant before probing circuits.
