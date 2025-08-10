# 📁 Project Structure

This document outlines the organized structure of the Blood Donation Android application.

## 🗂️ Directory Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/blooddonation/
│   │   │   ├── models/                    # Data Models
│   │   │   │   ├── BloodGroup.kt         # Blood group compatibility logic
│   │   │   │   ├── Donation.kt           # Donation records and history
│   │   │   │   ├── Donor.kt              # Donor profile model
│   │   │   │   ├── Hospital.kt           # Hospital information model
│   │   │   │   ├── Notification.kt       # Notification system models
│   │   │   │   └── Request.kt            # Blood request model
│   │   │   │
│   │   │   ├── ui/                       # UI Components
│   │   │   │   ├── auth/                 # Authentication screens
│   │   │   │   │   ├── AuthNavHost.kt    # Auth navigation
│   │   │   │   │   ├── LoginScreen.kt    # Login screen
│   │   │   │   │   └── RegisterScreen.kt # Registration screen
│   │   │   │   │
│   │   │   │   ├── donation/             # Donation related screens
│   │   │   │   │   ├── CreateDonateScreen.kt
│   │   │   │   │   ├── DonateScreen.kt
│   │   │   │   │   └── DonationHistory.kt
│   │   │   │   │
│   │   │   │   ├── request/              # Blood request screens
│   │   │   │   │   ├── CreateRequestScreen.kt
│   │   │   │   │   ├── RequestDetailsScreen.kt
│   │   │   │   │   ├── RequestListScreen.kt
│   │   │   │   │   └── RequestMapScreen.kt
│   │   │   │   │
│   │   │   │   ├── profile/              # Profile management
│   │   │   │   │   └── ProfileScreen.kt
│   │   │   │   │
│   │   │   │   ├── maps/                 # Map related screens
│   │   │   │   │   ├── CurrentLocationMapScreen.kt
│   │   │   │   │   └── LocationUtils.kt
│   │   │   │   │
│   │   │   │   ├── common/               # Common UI components
│   │   │   │   │   ├── BottomNavBar.kt
│   │   │   │   │   ├── LoadingScreen.kt
│   │   │   │   │   └── ...
│   │   │   │   │
│   │   │   │   ├── theme/                # App theme and styling
│   │   │   │   │   ├── Color.kt
│   │   │   │   │   ├── Theme.kt
│   │   │   │   │   └── Type.kt
│   │   │   │   │
│   │   │   │   ├── CalendarScreen.kt     # Calendar functionality
│   │   │   │   ├── HistoryScreen.kt      # History viewing
│   │   │   │   ├── HomeScreen.kt         # Home dashboard
│   │   │   │   ├── MainNavHost.kt        # Main navigation
│   │   │   │   └── NavGraph.kt           # Navigation graph
│   │   │   │
│   │   │   ├── services/                 # Firebase and other services
│   │   │   │   ├── FirebaseMessagingService.kt
│   │   │   │   └── ...
│   │   │   │
│   │   │   ├── utils/                    # Utility classes
│   │   │   │   ├── DateTimeUtils.kt      # Date/time operations
│   │   │   │   ├── LocationUtils.kt      # Location operations
│   │   │   │   └── ...
│   │   │   │
│   │   │   ├── BloodDonationApp.kt       # Application class
│   │   │   ├── FirebaseHelper.kt         # Firebase operations
│   │   │   └── MainActivity.kt           # Main activity
│   │   │
│   │   ├── AndroidManifest.xml           # App manifest
│   │   └── res/                          # Resources
│   │       ├── drawable/                 # Images and icons
│   │       ├── layout/                   # XML layouts (if any)
│   │       ├── mipmap/                   # App icons
│   │       ├── values/                   # Strings, colors, themes
│   │       └── xml/                      # XML configurations
│   │
│   ├── androidTest/                      # Android instrumentation tests
│   └── test/                             # Unit tests
│
├── build.gradle.kts                      # Module build configuration
├── google-services.json                 # Firebase configuration
└── proguard-rules.pro                   # ProGuard rules
```

## 📋 Models Overview

### Core Data Models

1. **Donor.kt** - Represents blood donors with profile information
2. **Request.kt** - Blood request with patient details and requirements
3. **Hospital.kt** - Hospital information with location and services
4. **Donation.kt** - Donation records and history tracking
5. **BloodGroup.kt** - Blood type compatibility and matching logic
6. **Notification.kt** - Notification system for alerts and updates

## 🎨 UI Architecture

### Screen Categories

1. **Authentication** (`ui/auth/`)
   - Login and registration flows
   - User onboarding

2. **Donation Management** (`ui/donation/`)
   - Create donation appointments
   - View donation history
   - Donor dashboard

3. **Request Management** (`ui/request/`)
   - Create blood requests
   - View and search requests
   - Request details and tracking

4. **Profile Management** (`ui/profile/`)
   - User profile viewing and editing
   - Settings and preferences

5. **Maps Integration** (`ui/maps/`)
   - Location-based features
   - Hospital and donor mapping

## 🛠️ Services & Utilities

### Services (`services/`)
- Firebase integration
- Push notification handling
- Background sync operations

### Utilities (`utils/`)
- Location calculations and mapping
- Date/time formatting and operations
- Common helper functions

## 🎯 Benefits of This Structure

### ✅ **Organized by Feature**
- Related functionality grouped together
- Easy to locate specific components
- Clear separation of concerns

### ✅ **Scalable Architecture**
- Easy to add new features
- Modular design for team development
- Clear dependency relationships

### ✅ **Maintainable Code**
- Consistent naming conventions
- Logical file organization
- Easy to understand and modify

### ✅ **Testable Design**
- Models separated from UI
- Services isolated for unit testing
- Clear interfaces between components

## 📝 Naming Conventions

- **Classes**: PascalCase (e.g., `BloodRequest`)
- **Files**: Match class names (e.g., `BloodRequest.kt`)
- **Packages**: lowercase with dots (e.g., `com.example.blooddonation.models`)
- **Functions**: camelCase (e.g., `calculateDistance`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_DONATION_UNITS`)

## 🔄 Migration Notes

When refactoring existing code:

1. Update import statements to new package locations
2. Update references to moved classes
3. Test all functionality after migration
4. Update documentation and comments

This structure provides a solid foundation for the Blood Donation app's continued development and maintenance.
