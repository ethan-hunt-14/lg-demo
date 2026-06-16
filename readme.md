# Gradle distribution version & Hilt/Ksp should be aligned for Hilt DI
- define those in build.gradle (project & app)
- coreKtx version aligned

#App Architecture

app
│
├── presentation
│   ├── user
│   │   ├── UserScreen.kt
│   │   ├── UserViewModel.kt
│   │   ├── UserUiState.kt
│   │   └── UserEvent.kt
│
├── domain
│   ├── model
│   │   └── User.kt
│   ├── repository
│   │   └── UserRepository.kt
│   └── usecase
│       └── GetUsersUseCase.kt
│
├── data
│   ├── remote
│   │   ├── UserApi.kt
│   │   └── dto
│   │       └── UserDto.kt
│   ├── repository
│   │   └── UserRepositoryImpl.kt
│   └── mapper
│       └── UserMapper.kt
│
├── di
│   └── NetworkModule.kt
│
└── test