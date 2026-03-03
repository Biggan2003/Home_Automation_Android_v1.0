# 🏠 Home Automation Android v1.0

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.0-purple.svg)](https://kotlinlang.org)
[![Firebase](https://img.shields.io/badge/Firebase-RealtimeDB-orange.svg)](https://firebase.google.com)
[![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg)](https://android-arsenal.com/api?level=24)

## 📱 Overview

A complete **IoT demonstration project** for home automation built with Android (Kotlin) and Firebase. Control your home devices remotely with real-time synchronization and monitor power consumption.

### ✨ Key Features

| Feature | Description |
|---------|-------------|
| **🔌 Device Control** | Control devices (Lights, Fan, AC, TV, Fridge, Cooker, Heater, Door Lock) |
| **⚡ Real-time Sync** | Firebase Realtime Database for instant updates across devices |
| **📊 Power Monitor** | Live power consumption tracking (50W - 1500W) with color indicators |
| **🎨 Modern UI** | Material Design 3 with CardView, switches, and smooth animations |
| **🔔 Smart Notifications** | Toast messages for success/failure feedback |
| **🌙 Status Tracking** | Real-time device status (ON/OFF) with visual feedback |

---

## 🚀 Technology Stack

- **Frontend:** Android, Kotlin, Material Design 3
- **Backend:** Firebase Realtime Database
- **Architecture:** MVVM pattern with LiveData
- **Libraries:** AndroidX, Firebase SDK, CardView

---

## 📸 Screenshots

```
```

---

## 🎯 Device Control List

### 🏠 Living Room
- 💡 Main Light (50W)
- 📺 Smart TV (150W)
- 💨 Ceiling Fan (75W)
- ❄️ Air Conditioner (1500W)

### 🍳 Kitchen
- 🧊 Refrigerator (200W)
- 🔥 Electric Cooker (1200W)
- 💧 Water Heater (800W)

### 🌳 Outdoor
- 🌅 Balcony Light (40W)
- ☀️ Tube Light (60W)
- 🔒 Main Door Lock (25W)

---

## ⚡ Power Consumption Color Codes

| Power Range | Color | Indication |
|-------------|-------|------------|
| < 1000W | 🟢 Green | Normal Usage |
| 1000W - 2000W | 🟠 Orange | High Usage |
| > 2000W | 🔴 Red | Critical Usage |

---

## 🛠️ Installation Guide

### Method 1: Direct APK Install
1. Download the latest APK from [Releases](https://github.com/Biggan2003/Home_Automation_Android_v1.0/releases)
2. Install on your Android device (Android 7.0+)
3. Grant necessary permissions
4. Start controlling!

### Method 2: Build from Source
```bash
# Clone the repository
git clone https://github.com/Biggan2003/Home_Automation_Android_v1.0.git

# Open in Android Studio
# Add your own google-services.json
# Build and run
```

---

## 🔧 Firebase Setup

To use this app with your own Firebase project:

1. Create a project at [Firebase Console](https://console.firebase.google.com)
2. Add an Android app with package name `com.example.homeautomation`
3. Download `google-services.json` and place it in `app/` folder
4. Enable Realtime Database with this structure:
```json
{
  "devices": {
    "living_room_light": boolean,
    "living_room_tv": boolean,
    "living_room_fan": boolean,
    "living_room_ac": boolean,
    "kitchen_fridge": boolean,
    "kitchen_cooker": boolean,
    "kitchen_heater": boolean,
    "outdoor_balcony": boolean,
    "outdoor_tube": boolean,
    "outdoor_door": boolean
  }
}
```

---

## 📥 Download

[![Download APK](https://img.shields.io/badge/Download-APK-brightgreen)](https://github.com/Biggan2003/Home_Automation_Android_v1.0/releases)

---

## 🎓 Learning Outcomes

This project demonstrates:
- ✅ Firebase Realtime Database integration
- ✅ Material Design UI implementation
- ✅ Real-time data synchronization
- ✅ Power consumption calculation logic
- ✅ Android lifecycle management
- ✅ Clean code architecture

---

## 🤝 Contributing

Feel free to fork this project and submit pull requests. For major changes, please open an issue first.

---

## 📄 License

This project is for educational purposes. All rights reserved.

---

## 👨‍💻 Developer

**Biggan2003**  
[GitHub Profile](https://github.com/Biggan2003)

---

### ⭐ Show your support

Give a ⭐ if you like this project!

---

**Happy Coding! 🚀**
