# 🍽️ Recipe Explorer — Android MVVM Compose Sample

A modern Android sample project built with:

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Hilt Dependency Injection
- Retrofit + OkHttp
- StateFlow
- Coroutines
- Material3

This project was designed as:

- a learning-focused production-style Android application
- a portfolio-ready Android sample
- a modern replacement for traditional XML-based architecture

---

# 📱 Project Overview

Recipe Explorer is a recipe browsing application that allows users to:

- Search recipes from a remote API
- View recipe details
- Navigate between screens using Compose Navigation
- Experience reactive UI updates using StateFlow
- Handle loading, success, and error states cleanly
- Learn modern Android architecture patterns

API Source:

https://www.themealdb.com/api.php

---

# 🧠 Main Learning Goals

This project focuses on learning and implementing:

- MVVM Architecture
- Reactive UI with Compose
- State management
- Dependency Injection
- Repository Pattern
- UseCase Layer
- UI State orchestration
- Error handling patterns
- Compose UI patterns
- Clean code principles
- SOLID principles
- Scalable project structure

---

# 🏗️ Architecture Overview

The project follows:

# MVVM + Repository + UseCase Architecture

```text
Presentation Layer
    ↓
ViewModel
    ↓
UseCase Layer
    ↓
Repository Layer
    ↓
Remote Data Source (Retrofit API)
```

---

# 📊 Full Architecture Flow Diagram

```text
┌─────────────────────────┐
│       Compose UI        │
│  HomeScreen / Detail    │
└──────────┬──────────────┘
           │
           ▼
┌─────────────────────────┐
│       ViewModel         │
│  HomeViewModel          │
│  RecipeDetailViewModel        │
└──────────┬──────────────┘
           │
           ▼
┌─────────────────────────┐
│       UseCases          │
│ SearchRecipesUseCase    │
│ GetRecipeDetailUseCase  │
└──────────┬──────────────┘
           │
           ▼
┌─────────────────────────┐
│      Repository         │
│ RecipeRepository        │
│ RecipeRepositoryImpl    │
└──────────┬──────────────┘
           │
           ▼
┌─────────────────────────┐
│     Retrofit API        │
│       RecipeApi         │
└──────────┬──────────────┘
           │
           ▼
┌─────────────────────────┐
│      Remote Server      │
│      TheMealDB API      │
└─────────────────────────┘
```

---

# 🧱 Layer Responsibilities

---

## 1. Presentation Layer

Package:

```text
presentation/
```

Responsible for:

- UI rendering
- user interactions
- collecting state
- observing flows
- navigation

Contains:

- Screens
- ViewModels
- UI State classes
- UI Events
- reusable UI components

---

## Why ViewModel Exists

ViewModel separates:

- UI logic

from:

- business logic

This prevents:

- fat Activities
- tightly coupled UI
- lifecycle issues

---

## State Management

The project uses:

```kotlin
StateFlow
```

instead of:

- LiveData

because:

- coroutine-friendly
- modern reactive API
- Flow ecosystem integration
- better Compose compatibility

---

## 2. Domain Layer

Package:

```text
domain/
```

Responsible for:

- business models
- business rules
- contracts/interfaces
- use cases

Contains:

- domain models
- repository interfaces
- use cases

---

## Why UseCases Exist

UseCases isolate:

- business logic

from:

- UI logic

Benefits:

- reusable logic
- testability
- scalability
- cleaner ViewModels

---

## Example

Instead of:

```kotlin
viewModel.searchRecipes()
```

with business logic inside ViewModel,

we use:

```kotlin
SearchRecipesUseCase
```

which centralizes business behavior.

---

## 3. Data Layer

Package:

```text
data/
```

Responsible for:

- API communication
- DTO handling
- mapping
- repository implementation

Contains:

- Retrofit API
- DTOs
- mappers
- repository implementation

---

## DTO vs Domain Model

DTO:

- mirrors server response

Domain Model:

- app-friendly clean model

This separation prevents:

- leaking API structure into UI
- tight coupling to backend

---

## Mapping Flow

```text
API Response
    ↓
DTO
    ↓
Mapper
    ↓
Domain Model
    ↓
UI
```

---

## 4. Core Layer

Package:

```text
core/
```

Responsible for:

- reusable shared utilities
- common UI components
- theme system
- helper classes

Contains:

- Resource wrapper
- SafeApiCall
- LoadingView
- ErrorView
- EmptyState
- Theme system

---

# 🎨 Design System

The project includes a lightweight design system:

```text
theme/
    Color.kt
    Type.kt
    Shapes.kt
    Dimens.kt
```

Benefits:

- consistent UI
- scalable styling
- maintainability
- reusable spacing/typography

---

# 🔁 State Flow Architecture

UI follows unidirectional data flow:

```text
User Action
    ↓
ViewModel Event
    ↓
State Update
    ↓
Compose Recomposition
```

---

# 🔄 Example User Flow

```text
User types search query
    ↓
ViewModel receives query
    ↓
UseCase executes API request
    ↓
Repository fetches data
    ↓
StateFlow emits new state
    ↓
Compose UI recomposes automatically
```

---

# ⚡ Reactive UI

Jetpack Compose automatically recomposes UI when state changes.

The project uses:

```kotlin
collectAsStateWithLifecycle()
```

to safely observe state inside composables.

---

# 🔍 Search Debounce

Search uses:

```kotlin
debounce()
```

to avoid excessive API calls.

Benefits:

- reduced network usage
- smoother UX
- production-grade search behavior

---

# 📦 Dependency Injection

The project uses:

# Hilt

Benefits:

- automatic dependency graph
- scalable architecture
- lifecycle-aware injection
- easier testing

---

# Dependency Flow

```text
NetworkModule
    ↓
Retrofit
    ↓
RecipeApi
    ↓
RepositoryImpl
    ↓
UseCase
    ↓
ViewModel
```

---

# 🌐 Networking

Networking stack:

- Retrofit
- OkHttp
- Kotlin Serialization

Features:

- structured API layer
- logging interceptor
- centralized error handling

---

# ❌ Error Handling

The project uses:

```kotlin
Resource<T>
```

wrapper for:

- Success
- Error
- Loading

This creates predictable UI state management.

---

## Example

```kotlin
when(result) {

    is Resource.Success -> {}

    is Resource.Error -> {}

    Resource.Loading -> {}

}
```

---

# 📱 Navigation

Navigation uses:

# Navigation Compose

Benefits:

- fully declarative navigation
- type-safe route generation
- Compose-native API

---

# 🖼️ Image Loading

Image loading uses:

# Coil

Benefits:

- Compose integration
- coroutine-based
- lightweight
- modern replacement for Glide/Picasso

---

# ✨ UI Features

Implemented UI features:

✅ Search Screen  
✅ Recipe List  
✅ Detail Screen  
✅ Shimmer Loading  
✅ Error State UI  
✅ Empty State UI  
✅ Snackbar Events  
✅ Floating Action Button  
✅ Material3 UI  
✅ Dark Theme Support

---

# 🧵 Coroutines Usage

The project uses:

- viewModelScope
- suspend functions
- Flow
- StateFlow
- debounce
- collectLatest

Benefits:

- structured concurrency
- lifecycle awareness
- readable async code

---

# 🧩 SOLID Principles Applied

---

## Single Responsibility Principle

Each class has one responsibility.

Example:

- API handles networking
- Repository handles data
- UseCase handles business logic
- ViewModel handles UI state

---

## Dependency Inversion Principle

Presentation layer depends on:

- interfaces

not implementations.

Example:

```kotlin
RecipeRepository
```

instead of:

```kotlin
RecipeRepositoryImpl
```

---

# 🧠 Compose vs XML Mindset

This project intentionally uses Compose to learn:

# Declarative UI

Instead of:

```text
findViewById()
setText()
notifyDataSetChanged()
```

Compose uses:

```text
State → UI
```

The UI becomes a function of state.

---

# 📂 Project Structure

```text
com.geekstudio.recipeexplorer

core/
    common/
    ui/
        theme/

data/
    remote/
        api/
        dto/
        mapper/
    repository/

di/

domain/
    model/
    repository/
    usecase/

presentation/
    navigation/
    home/
        components/
    detail/
```

---

# 🚀 Future Improvements

Possible future enhancements:

- Room database
- Offline caching
- Paging3
- Favorites persistence
- DataStore
- Authentication
- Unit Testing
- UI Testing
- Multi-module architecture
- CI/CD
- Dynamic theming

---

# 🧪 Suggested Testing Improvements

Future testing stack:

- JUnit
- Turbine
- Mockk
- Compose UI Testing

---

# 📈 Performance Considerations

Implemented:

- LazyColumn
- stable UI state
- debounce search
- rememberSaveable
- isolated recomposition

---

# 🔥 Why This Project Is Valuable

This project demonstrates:

- modern Android architecture
- production-ready Compose usage
- scalable code organization
- clean state management
- enterprise-level Android patterns

Suitable for:

- portfolio
- interviews
- GitHub showcase
- Android architecture learning

---

# 🛠️ Tech Stack

| Category | Technology |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Architecture | MVVM |
| Async | Coroutines + Flow |
| DI | Hilt |
| Networking | Retrofit + OkHttp |
| Serialization | Kotlin Serialization |
| Image Loading | Coil |
| Navigation | Navigation Compose |
| State Management | StateFlow |
| Design System | Material3 |

---

# ⚙️ Setup Instructions

## 1. Clone Project

```bash
git clone https://github.com/samanshah/recipe-explorer.git
```

---

## 2. Open in Android Studio

Recommended:

- Android Studio Koala or newer

---

## 3. Sync Gradle

Wait until all dependencies are downloaded.

---

## 4. Run Project

Run the app on:

- Emulator
- Physical device

Minimum SDK recommended:

```text
API 24+
```

---

# 📄 License

This project is intended for:

- learning
- portfolio usage
- architectural practice
- interview preparation

---

# 👨‍💻 Author

Android Developer focused on:

- modern Android architecture
- scalable mobile applications
- reactive UI systems
- Kotlin-first development