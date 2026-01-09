# Source Code Directory

This directory contains the main source code for the Internet Café Inventory Management System.

## 📁 Structure

```
src/
├── main/
│   ├── java/
│   │   ├── com/example/cw_test_1601/    # Main application package
│   │   └── module-info.java             # Java module descriptor
│   └── resources/
│       └── com/example/cw_test_1601/    # FXML layouts, CSS, icons
└── Test/                                 # Test validators (legacy location)
```

## 📦 Main Package: `com.example.cw_test_1601`

### Core Classes

#### Application Entry Point
- **`Application.java`** - Main entry point, handles login and application initialization

#### Controllers (UI Logic)
- **`Controller.java`** - Main controller for navigation and menu management
- **`AID.java`** - Add Item Details controller
- **`DID.java`** - Delete Item Details controller
- **`UID.java`, `UID2.java`** - Update Item Details controllers
- **`VID.java`** - View Items controller
- **`SDD.java`** - Select Dealer Details controller
- **`VRL.java`** - View Random Dealers controller
- **`LDI1.java`, `LDI2.java`** - Load Dealer Items controllers
- **`Available.java`** - Available items controller

#### Model Classes (Data)
- **`Items.java`** - Item entity with all attributes
- **`Dealer.java`** - Dealer entity
- **`AvailableItems.java`** - Available items model
- **`DealerItems.java`** - Dealer items model

#### Utility Classes
- **`Storage.java`** - Base class for data persistence
- **`SID.java`** - Storage interface/implementation
- **`ImageThumbnail.java`** - Image handling utilities

### Resources Directory

#### FXML Files (UI Layouts)
- `Login.fxml` - Login screen
- `Home.fxml` - Main menu
- `AID.fxml` - Add Item Details form
- `DID.fxml` - Delete Item Details screen
- `UID 1.fxml`, `UID 2.fxml` - Update Item Details forms
- `VID.fxml` - View Items screen
- `SDD.fxml` - Select Dealer Details screen
- `VRL.fxml` - View Random Dealers screen
- `LDI 1.fxml`, `LDI 2.fxml` - Load Dealer Items screens
- `Available.fxml` - Available items screen

#### Styling
- `Application.css` - Global stylesheet

#### Icons
- `Icons/` - Application icons (add, delete, update, save, etc.)

## 🏗️ Architecture

### MVC Pattern
The application follows a Model-View-Controller pattern:
- **Model:** `Items.java`, `Dealer.java`, data classes
- **View:** FXML files in `resources/`
- **Controller:** All `*Controller.java` classes

### Package Organization
```
com.example.cw_test_1601
├── Application.java          # Entry point
├── Controller.java           # Main controller
├── [Feature]Controller.java  # Feature-specific controllers
├── [Entity].java            # Data models
└── [Utility].java           # Helper classes
```

## 🔑 Key Design Patterns

1. **Encapsulation:** All entity classes use private fields with public getters
2. **Inheritance:** Controllers extend `Storage` base class
3. **Separation of Concerns:** Clear separation between UI, logic, and data

## 📝 Code Organization Principles

- **Single Responsibility:** Each class has a specific purpose
- **Naming Conventions:** Clear, descriptive class names
- **Package Structure:** Logical grouping of related classes
- **Resource Management:** FXML and resources in separate directory

## 🚀 Building from Source

```bash
# Compile
mvn clean compile

# Run
mvn javafx:run

# Package
mvn clean package
```

## 📚 Module System

The project uses Java's module system (`module-info.java`):
- Defines module dependencies
- Exports required packages
- Requires JavaFX modules

## 🔍 Code Quality

- **Comments:** Key methods and classes are documented
- **Indentation:** Consistent formatting
- **Naming:** Follows Java conventions
- **Structure:** Logical organization

---

**Note:** This is the main source directory. All application logic, UI layouts, and resources are organized here following Java and JavaFX best practices.

