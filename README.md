# 🩸 Blood Donation App

A comprehensive Android application built with Jetpack Compose and Firebase that connects blood donors with those in urgent need, facilitating life-saving blood donations through real-time matching and location-based services.


### [📥 Live Demo Blood Donation App](https://drive.google.com/file/d/1R6QqsG-RYsYJKFnh9HovvSPDErE9Otw7/view?usp=sharing)

## 📱 Features

### 🔐 Authentication
- **User Registration** with email and password
- **Secure Login** with Firebase Authentication
- **Profile Management** with donor information

### 🎯 Core Functionality
- **Blood Request Creation** with patient details and urgency levels
- **Smart Donor Matching** based on blood type compatibility and location
- **Real-time Request Tracking** with status updates
- **Hospital Integration** with location-based hospital selection
- **Donation History** tracking for donors and recipients

### 🗺️ Location Services
- **Interactive Maps** showing nearby donors and hospitals
- **Distance Calculation** to hospitals and donors
- **Route Navigation** with Google Maps integration
- **Location-based Search** and filtering

### 🔔 Notifications
- **Emergency Alerts** for urgent blood requests
- **Push Notifications** via Firebase Cloud Messaging
- **Real-time Updates** on request status

## 🛠️ Tech Stack

### **Frontend**
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern declarative UI framework
- **Material 3** - Latest Material Design components
- **Navigation Compose** - Type-safe navigation

### **Backend & Database**
- **Firebase Authentication** - User management and security
- **Firebase Realtime Database** - Real-time data synchronization
- **Firebase Cloud Messaging** - Push notifications
- **Firebase Crashlytics** - Crash reporting and analytics

### **Maps & Location**
- **Google Maps SDK** - Interactive mapping
- **Maps Compose** - Seamless integration with Compose
- **Location Services** - GPS and network location tracking
- **Google Directions API** - Route calculation

### **Development Tools**
- **Gradle with Kotlin DSL** - Build system
- **Version Catalogs** - Dependency management
- **ProGuard** - Code obfuscation for production

## 📁 Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/blooddonation/
│   │   │   ├── models/           # Data models
│   │   │   │   ├── Donor.kt
│   │   │   │   ├── Request.kt
│   │   │   │   ├── Hospital.kt
│   │   │   │   └── Donation.kt
│   │   │   ├── ui/               # UI components
│   │   │   │   ├── auth/         # Authentication screens
│   │   │   │   ├── donation/     # Donation related screens
│   │   │   │   ├── request/      # Blood request screens
│   │   │   │   ├── profile/      # Profile management
│   │   │   │   ├── maps/         # Map related screens
│   │   │   │   └── theme/        # App theme and styling
│   │   │   ├── services/         # Firebase and other services
│   │   │   ├── utils/            # Utility classes
│   │   │   ├── MainActivity.kt
│   │   │   └── BloodDonationApp.kt
│   │   ├── AndroidManifest.xml
│   │   └── res/                  # Resources (layouts, strings, etc.)
│   └── test/                     # Unit tests
├── build.gradle.kts
└── google-services.json
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24 or higher
- Google Play Services
- Firebase project setup

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/ammya69/Blood-Donation.git
   cd Blood-Donation
   ```

2. **Firebase Setup**
   - Create a new Firebase project at [Firebase Console](https://console.firebase.google.com)
   - Add an Android app to your project
   - Download `google-services.json` and place it in the `app/` directory
   - Enable the following services:
     - Authentication (Email/Password)
     - Realtime Database
     - Cloud Messaging
     - Crashlytics

3. **Google Maps Setup**
   - Get a Google Maps API key from [Google Cloud Console](https://console.cloud.google.com)
   - Add the API key to `app/src/main/res/values/strings.xml`:
     ```xml
     <string name="google_maps_api_key">YOUR_API_KEY_HERE</string>
     ```

4. **Build and Run**
   ```bash
   ./gradlew assembleDebug
   ```
   Or open the project in Android Studio and run it.

## 📋 Permissions

The app requires the following permissions:

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.WAKE_LOCK" />
```

## 🎨 UI/UX Features

### **Modern Design**
- Material 3 design system
- Dark/Light theme support
- Responsive layouts for different screen sizes
- Intuitive navigation with bottom tabs

### **Accessibility**
- Screen reader support
- High contrast colors
- Large touch targets
- Keyboard navigation support

## 🔧 Configuration

### **Build Variants**
- **Debug** - Development build with debugging enabled
- **Release** - Production build with ProGuard optimization

### **Firebase Configuration**
The app uses Firebase for:
- User authentication and profile management
- Real-time data synchronization
- Push notifications for emergency alerts
- Crash reporting and analytics

## 📱 Screenshots

| Login Screen | Donor Dashboard | Blood Request | Maps View |
|--------------|----------------|---------------|-----------|
| 🔐 | 🩸 | 📋 | 🗺️ |

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Firebase for backend services
- Google Maps for location services
- Material Design for UI components
- The blood donation community for inspiration

## 📞 Support

If you encounter any issues or have questions, please:
1. Check the [Issues](https://github.com/ammya69/Blood-Donation/issues) page
2. Create a new issue if your problem isn't already listed
3. Contact the development team

## 🌟 Future Enhancements

- [ ] AI-powered donor matching
- [ ] Wearable device integration
- [ ] Multi-language support
- [ ] Blockchain verification
- [ ] Video calling for emergencies
- [ ] Integration with hospital systems

---

**Made with ❤️ for saving lives through technology**

*This app is for informational purposes only and should not replace professional medical advice. Always consult healthcare professionals for medical decisions.*

