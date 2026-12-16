<div align="center">

<img src="assets/atmos-hero-banner.jpg" alt="Atmos Weather — Beyond the Forecast" width="100%" />

# Atmos Weather

### Beyond the Forecast

**A cross-platform weather and environmental intelligence app built with Kotlin Multiplatform and Compose Multiplatform.**

[![Kotlin](https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose-Multiplatform-4285F4?logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/compose-multiplatform/)
[![Open-Meteo](https://img.shields.io/badge/Weather-Open--Meteo-0B6E99)](https://open-meteo.com/)
[![License](https://img.shields.io/badge/License-TBD-lightgrey.svg)](#license)
[![Contributions](https://img.shields.io/badge/Contributions-Welcome-brightgreen.svg)](#contributing)

[Overview](#overview) · [Features](#features) · [UI Design](#ui-design) · [Architecture](#architecture) · [Tech Stack](#technology-stack) · [Roadmap](#roadmap) · [Contributing](#contributing)

</div>

---

## Overview

Atmos Weather is an advanced personal weather application designed to make weather information useful, understandable, and beautiful. It combines everyday forecasts with deeper meteorological and environmental data, including air quality, pollen, UV, historical conditions, weather-model comparisons, marine conditions, and river-discharge information.

The project is being built as a **Kotlin Multiplatform (KMP) + Compose Multiplatform (CMP)** application, with a shared UI and shared application logic across:

- **Android**
- **iOS**
- **Desktop** (JVM desktop)
- **Web** (Kotlin/Wasm)

The goal is to maintain one coherent product experience and maximise code reuse while allowing platform-specific integrations where they make sense.

> **Project status:** UI/UX concepts and design assets are available. Application implementation is in progress/planned. Features, platform support, and integrations should be considered works in progress until implemented and tested.

## Features

### Weather and forecasts
- Current conditions, apparent temperature, weather description, sunrise and sunset.
- Hourly forecasts with interactive charts and precipitation probability.
- Extended daily forecasts (up to the range supported by the selected Open-Meteo endpoint/model).
- Detailed meteorological measurements such as humidity, dew point, pressure, cloud cover, visibility, wind and gusts.
- Location search, device location, recent places, and favourite locations.
- Multiple-location weather comparison.

### Environmental insights
- Air-quality indices and pollutant measurements where supported by the data source.
- Pollen information for supported regions and species.
- UV index, solar radiation, sunrise, sunset, and daylight duration.
- Historical weather exploration and charting.
- Weather-model comparison when models are available for the selected location.
- Marine conditions, waves, swell, and sea-surface information where available.
- River-discharge and flood-related data where available.

### Maps, alerts, and personalisation
- Weather map concepts with selectable layers and timelines.
- User-configurable weather threshold alerts.
- Official severe-weather warnings through suitable official warning providers.
- Light and dark themes.
- Metric and imperial units.
- Offline access to previously cached information.

**Data availability varies** by location, model, endpoint, and provider. The app should show unavailable values as `—` or `N/A`, not as zero, and should identify the data source and last-updated time.

## UI Design

The visual direction is **calm, scientific, modern, and atmospheric**. The interface uses clear information hierarchy and data-dense cards without making the experience feel crowded.

### Brand and visual direction

<img src="assets/atmos-light-dark-preview.jpg" alt="Atmos Weather light and dark theme design preview" width="100%" />

<img src="assets/atmos-app-store-poster.jpg" alt="Atmos Weather promotional design poster" width="48%" />
<img src="assets/atmos-app-icon.jpg" alt="Atmos Weather app icon" width="24%" />

### Design principles
- **Clarity first:** surface the most useful weather information immediately; keep advanced measurements discoverable.
- **Progressive disclosure:** everyday users see a clean forecast, while enthusiasts can explore deeper meteorological data.
- **Consistent across devices:** shared visual language, navigation concepts, components, and interaction patterns.
- **Accessible:** readable contrast, scalable text, meaningful labels, and reduced-motion support.
- **Data integrity:** always distinguish current, forecast, historical, cached, and official-warning information.

### Colour palette

| Token | Colour | Usage |
|---|---|---|
| Midnight Navy | `#101B2D` | Brand and structural surfaces |
| Deep Navy | `#17263D` | Secondary dark surfaces |
| Atmospheric Blue | `#2563EB` | Primary actions and active states |
| Sky Blue | `#60A5FA` | Highlights and forecast data |
| Cyan | `#38BDF8` | Precipitation and chart accents |
| Light Background | `#F5F7FA` | Light theme background |
| Dark Background | `#0B1220` | Dark theme background |
| Surface Dark | `#172235` | Dark theme cards |
| Surface Light | `#FFFFFF` | Light theme cards |
| Muted Text | `#94A3B8` | Secondary text in dark mode |

Weather semantics use restrained accents for sunny, cloudy, rain, thunderstorm, snow, extreme heat, and extreme cold. Semantic colours should always be paired with text or an icon.

### Typography and layout
- **Manrope:** display temperatures, large values, and screen headings.
- **Inter:** body copy, labels, tables, and detailed weather measurements.
- **Source Code Pro:** coordinates, model identifiers, and timestamps.
- Use tabular numerals for measurements and time-series values.
- Use a 4px/8px spacing rhythm and consistent rounded surfaces.

### Responsive navigation
| Form factor | Navigation pattern | Layout |
|---|---|---|
| Mobile | Six-item bottom navigation | Single-column, vertically scrollable dashboard |
| Tablet | Navigation rail | Two-column cards and charts where suitable |
| Desktop / Web | Collapsible side navigation | Responsive dashboard grid and persistent top bar |

Primary destinations: **Home, Forecast, Insights, Explore, Alerts, Settings**.

### Designed screens

The supplied design package includes desktop and mobile screen concepts for:
- Onboarding and first-run setup
- Home dashboard
- Search and location selection
- Hourly and 16-day forecasts
- Detailed weather measurements
- Air quality and pollen
- UV and sun information
- Weather-model comparison
- Historical weather
- Weather maps
- Marine weather
- Flood monitoring
- Locations and comparison
- Official warnings and custom alerts
- Notification settings
- Offline mode
- Empty, loading, and error states

The original Stitch-generated HTML prototypes and design-system references are maintained in the design source package. Add or link those files in the repository when integrating the designs into the application.

## Architecture

Atmos Weather follows a **convention-based, multi-module Gradle architecture**. Build conventions and reusable Gradle configuration live in `build-logic`. Shared foundations live under `core`, and product features are isolated under `feature`.

### High-level architecture

```mermaid
flowchart TB
    subgraph APP["composeApp — Compose Multiplatform entry point"]
      UI["Shared application UI and navigation"]
    end

    subgraph FEATURES["feature/* — vertical feature modules"]
      F1["home"]
      F2["forecast"]
      F3["air-quality"]
      F4["weather-map"]
      F5["alerts"]
      F6["other features"]
    end

    subgraph CORE["core/* — shared foundations"]
      DOMAIN["domain"]
      DATA["data"]
      NETWORK["network — Ktor"]
      DATABASE["database — Room"]
      DESIGN["ui + designsystem"]
      COMMON["common / utilities"]
    end

    API["Open-Meteo APIs"]
    FIREBASE["Firebase Cloud Messaging"]
    LOCAL["Local Room database"]

    UI --> FEATURES
    FEATURES --> CORE
    DATA --> NETWORK
    DATA --> DATABASE
    NETWORK --> API
    DATABASE --> LOCAL
    F5 --> FIREBASE
```

### Suggested repository structure

This is the intended module organisation. Individual modules can be introduced incrementally as the implementation grows.

```text
atmos-weather/
├── androidApp/                    # Android platform entry point, if separated
├── iosApp/                        # iOS application host and Xcode project
├── composeApp/                    # Shared Compose Multiplatform app
│   └── src/
│       ├── commonMain/
│       ├── androidMain/
│       ├── iosMain/
│       ├── jvmMain/
│       └── wasmJsMain/
│
├── build-logic/                   # Convention plugins and shared build configuration
│   └── convention/
│
├── core/
│   ├── common/                    # Shared primitives and utilities
│   ├── domain/                    # Core domain contracts and shared use cases
│   ├── data/                      # Core repository implementations and mappings
│   ├── network/                   # Ktor client, API configuration and serializers
│   ├── database/                  # Room database, entities and DAOs
│   ├── datastore/                 # User preferences and app settings
│   ├── ui/                        # Shared UI primitives
│   ├── designsystem/              # Theme, tokens, typography and components
│   ├── navigation/                # Navigation contracts and shared routes
│   ├── location/                  # Location abstractions and platform bindings
│   └── notifications/             # Notification abstractions and platform bindings
│
├── feature/
│   ├── home/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   ├── forecast/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   ├── hourly/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   ├── air-quality/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   ├── weather-details/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   ├── weather-map/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   ├── alerts/
│   │   ├── domain/
│   │   ├── core/
│   │   └── presentation/
│   └── ...                         # Other independently scoped features
│
├── gradle/
│   └── libs.versions.toml          # Version catalog
├── docs/                           # Architecture, decisions and contributor docs
├── LICENSE
├── CONTRIBUTING.md
├── CODE_OF_CONDUCT.md
└── README.md
```

### Module responsibilities

| Layer | Responsibility |
|---|---|
| `build-logic` | Convention plugins, common compiler options, dependency conventions, and build reuse |
| `core:domain` | Shared business rules, core entities, and use cases |
| `core:data` | Shared repository implementations and data mapping |
| `core:network` | Ktor configuration, API clients, request handling, and serialization |
| `core:database` | Room database, entities, DAOs, and persistence |
| `core:ui` | Reusable UI primitives shared by features |
| `core:designsystem` | Design tokens, themes, typography, shapes, and canonical components |
| `feature:<name>:domain` | Feature-specific business models, repository contracts, and use cases |
| `feature:<name>:core` | Feature data sources, repository implementations, and internal coordination |
| `feature:<name>:presentation` | Compose screens, state holders/ViewModels, and UI events |

Keep dependencies pointing inward: presentation depends on its feature domain and shared UI foundations; feature data/core implements domain contracts; domain modules should not depend on presentation or platform UI.

### Feature module pattern

Each feature uses the same three-part structure:

```text
feature/forecast/
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
├── core/
│   ├── datasource/
│   ├── mapper/
│   └── repository/
└── presentation/
    ├── component/
    ├── screen/
    ├── state/
    └── navigation/
```

Not every feature needs all these packages on day one. Keep modules small and extract additional modules when there is a clear boundary or reuse case.

## Technology Stack

| Area | Technology | Purpose |
|---|---|---|
| Language | Kotlin | Primary implementation language |
| Multiplatform | Kotlin Multiplatform | Share business and data logic |
| UI | Compose Multiplatform | Shared UI for Android, iOS, Desktop, and Web |
| Build | Gradle Kotlin DSL | Build and dependency configuration |
| Build conventions | Included `build-logic` build | Convention plugins and standardised module setup |
| Dependency versions | Gradle Version Catalog | Central dependency version management |
| Networking | Ktor Client | HTTP client and API communication |
| Serialization | Kotlinx Serialization | JSON encoding and decoding |
| Local persistence | Room | Offline cache and structured local storage |
| Weather provider | Open-Meteo | Forecast, historical, air-quality, marine, and flood data where supported |
| Notifications | Firebase Cloud Messaging | Push messaging integration for supported platforms |
| UI architecture | Unidirectional data flow | Predictable state and event handling |
| Testing | Kotlin test tooling | Unit, integration, and platform tests |

Platform-specific capabilities (location, background work, notification delivery, widgets, and web service workers) should be implemented behind shared interfaces with platform-specific implementations as needed.

### Data flow

```mermaid
flowchart LR
    SCREEN["Compose UI"] --> STATE["State holder / ViewModel"]
    STATE --> USECASE["Use case"]
    USECASE --> REPO["Repository contract"]
    REPO --> CACHE["Room cache"]
    REPO --> REMOTE["Ktor data source"]
    REMOTE --> METEO["Open-Meteo"]
    CACHE --> REPO
    REPO --> STATE
    STATE --> SCREEN
```

### Offline-first behaviour
1. Read the latest available cached response from Room.
2. Render cached information immediately when available.
3. Display its timestamp and make stale data visually clear.
4. Decide whether a refresh is needed.
5. Fetch updated data through Ktor when connectivity is available.
6. Map the response into domain models and persist it.
7. Emit the refreshed state to the UI.
8. Preserve useful cached data when requests fail.

Do not present cached data as live data. Treat missing values as unavailable rather than converting them to zero.

### Notifications
Firebase Cloud Messaging is the planned push-messaging integration. Delivery and setup differ by platform:
- Android: FCM integration.
- iOS: FCM with the required Apple Push Notification service configuration.
- Web: FCM web messaging with the required browser/service-worker setup.
- Desktop: use platform notification APIs or a compatible delivery approach; do not assume the same FCM client support as Android or Web.

User-defined weather threshold alerts and official severe-weather warnings are different concepts. Clearly label their source and avoid presenting app-generated thresholds as official warnings.

## Open-Meteo Data Sources

Atmos Weather uses [Open-Meteo](https://open-meteo.com/) as its planned primary weather-data provider.

Relevant API families include:
- [Forecast API](https://open-meteo.com/en/docs)
- [Geocoding API](https://open-meteo.com/en/docs/geocoding-api)
- [Air Quality API](https://open-meteo.com/en/docs/air-quality-api)
- [Historical Weather API](https://open-meteo.com/en/docs/historical-weather-api)
- [Marine Weather API](https://open-meteo.com/en/docs/marine-weather-api)
- [Flood API](https://open-meteo.com/en/docs/flood-api)
- [Elevation API](https://open-meteo.com/en/docs/elevation-api)

Some visual or data experiences may require additional providers or local calculations. For example, complete radar/satellite map layers, official warnings, and lunar information should not be assumed to come from the standard forecast endpoint.

**Attribution and terms:** review the current [Open-Meteo licence](https://open-meteo.com/en/license) and [pricing/usage terms](https://open-meteo.com/en/pricing) before release. Follow the applicable attribution requirements, usage limits, and non-commercial/commercial conditions. The project should display appropriate source attribution in the UI.

## Development Setup

### Prerequisites
- A compatible JDK for the Gradle/Compose Multiplatform versions used by the project.
- Android Studio or IntelliJ IDEA with Kotlin Multiplatform support.
- Xcode for building and running the iOS application on macOS.
- The Android SDK for Android builds.
- A supported browser for the Web target.

### Getting started
The exact commands depend on the Gradle tasks and target names configured in the repository. Once the project build is in place:

1. Clone the repository.
2. Open the root project in Android Studio or IntelliJ IDEA.
3. Allow Gradle to sync and resolve dependencies.
4. Configure any required Firebase project files and platform credentials.
5. Run the relevant Android, iOS, Desktop, or Web target from the IDE or the Gradle tasks available in the project.

```bash
git clone https://github.com/<your-github-username>/atmos-weather.git
cd atmos-weather
```

> **Build commands:** add the verified Gradle commands here once the target names and run configurations are established. Avoid copying generic task names that may not exist in this project.

### Configuration and secrets
- Do not commit Firebase service-account keys, private credentials, signing keys, or local secrets.
- Keep platform configuration files and local properties out of version control when they contain sensitive project-specific information.
- Document required public configuration separately from secrets.
- Never put a privileged Firebase Admin credential in a client application.

## Roadmap

The roadmap is indicative; priorities may change as the application is implemented.

- [ ] Repository foundation and Gradle convention plugins in `build-logic`
- [ ] Shared Compose Multiplatform app shell and navigation
- [ ] Design system and reusable UI components
- [ ] Ktor client and Open-Meteo forecast integration
- [ ] Location search and saved locations
- [ ] Room persistence and offline-first repository flow
- [ ] Home dashboard
- [ ] Hourly and extended forecasts
- [ ] Detailed weather measurements
- [ ] Air quality, pollen, UV, and sun insights
- [ ] Historical weather and model comparison
- [ ] Weather maps and additional map data providers
- [ ] Marine and flood information
- [ ] Custom alerts and official warning integrations
- [ ] Firebase messaging integrations where supported
- [ ] Desktop and Web platform refinement
- [ ] Accessibility, performance, and automated testing
- [ ] Release preparation and documentation

## Contributing

Contributions, ideas, bug reports, and constructive feedback are welcome. Atmos Weather is intended to be an open and collaborative project.

### Ways to contribute
- Report bugs or request features through GitHub Issues.
- Improve documentation and examples.
- Submit UI/UX improvements that follow the design system.
- Add or improve API integrations.
- Improve offline behaviour, data mapping, and test coverage.
- Help with accessibility, performance, and platform-specific behaviour.

### Contribution workflow
1. Check existing issues and discussions before starting substantial work.
2. Open an issue to discuss larger features or architectural changes.
3. Fork the repository.
4. Create a focused branch from the default branch.
5. Make a small, well-scoped change.
6. Add or update tests and documentation.
7. Run the relevant checks available in the project.
8. Open a pull request describing the change, rationale, testing, and screenshots for UI changes.

Suggested branch names:

```text
feature/short-description
fix/short-description
docs/short-description
refactor/short-description
```

### Pull request expectations
- Keep pull requests focused and reviewable.
- Follow existing naming, formatting, and module conventions.
- Avoid introducing unnecessary dependencies.
- Keep shared code platform-neutral where practical.
- Add tests for business logic and data mapping.
- Include before/after screenshots for visual changes.
- Explain any platform limitations or API coverage assumptions.
- Never include credentials, private keys, or personal location data.

Before accepting external contributions, add repository-specific `CONTRIBUTING.md` and `CODE_OF_CONDUCT.md` files and select a project licence.

## Project Principles

1. **One shared experience:** maximise shared UI and logic across supported targets.
2. **Modular by design:** keep features independently understandable and maintainable.
3. **Offline-aware:** cached information remains useful, with freshness clearly communicated.
4. **Respect the data:** preserve source, units, timestamps, model identity, and uncertainty.
5. **Platform-aware:** share what should be shared and isolate platform-specific capabilities.
6. **Open collaboration:** make the project approachable for contributors.

## License

A project licence has not yet been specified. Until a licence is selected and added to the repository, all rights remain with the copyright holder and reuse should not be assumed to be permitted.

If you intend to accept public contributions, choose a licence and add a `LICENSE` file before describing the repository as open source. Also document the licence and attribution obligations for third-party data and assets.

---

<div align="center">

**Atmos Weather — Beyond the Forecast**

Built with Kotlin Multiplatform · Compose Multiplatform · Open-Meteo

</div>
