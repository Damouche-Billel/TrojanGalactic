# Trojan Galactic
Author: Billel Damouche [120528]

A sci-fi themed Android application that serves as a comprehensive guide for a stealth-based space game. The app provides players with essential information about enemies, survival tips, gameplay mechanics, and story elements.

## Features

- **Enemy Database**: Detailed information about various enemy types including Guards, Automated Turrets, Patrol Drones, and more
- **Survival Tips**: Categorized tips and strategies for gameplay
- **How to Play**: Complete gameplay instructions and mechanics
- **Game Story**: Background narrative and lore
- **Audio Integration**: Background music management

## Architecture

The application follows a clean architecture pattern with clear separation of concerns:

### Core Components

- **Enemy System**: Abstract base class with concrete implementations for different enemy types
- **Tip Management**: Categorized survival tips with filtering capabilities  
- **Fragment-based UI**: Modular interface components for different sections
- **Audio Management**: Background music control throughout the app

### Key Classes

- `Enemy` - Abstract base class demonstrating inheritance and polymorphism
- `EnemyManager` - Handles enemy data and operations
- `TipManager` - Manages survival tips by category
- `BackgroundMusicManager` - Controls audio playback

## Object-Oriented Principles

The codebase demonstrates solid OOP principles:

- **Encapsulation**: Private fields with controlled access through public methods
- **Inheritance**: Enemy hierarchy with shared behavior and specialized implementations
- **Polymorphism**: Abstract methods implemented differently by each enemy type
- **Abstraction**: Clear interfaces hiding implementation complexity

## Project Structure

```
app/src/main/java/com/billeldamouche/trojangalactic/
├── MainActivity.java
├── audio/
│   └── BackgroundMusicManager.java
├── enemies/
│   ├── Enemy.java (Superclass)
│   ├── SecurityGuard.java
│   ├── AutomatedTurret.java
│   ├── PatrolDrone.java
│   └── EnemyManager.java
├── tips/
│   ├── Tip.java
│   ├── TipCategory.java
│   └── TipManager.java
└── ui/
    ├── enemies/
    ├── howtoplay/
    ├── menu/
    ├── story/
    ├── tips/
    └── welcome/
```

## Technologies

- Java
- Android SDK
- Material Design Components
- Fragment Navigation

## Theme

The app features a dark sci-fi aesthetic with purple and cyan color schemes, complementing the space-themed gameplay guide
