# 💰 Extense - Personal Finance Manager

<div align="center">

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)
![Material Design](https://img.shields.io/badge/Material%20Design-757575?style=for-the-badge&logo=material-design&logoColor=white)

**A modern Android app for managing your personal finances with ease**

[Features](#-features) • [Screenshots](#-screenshots) • [Tech Stack](#-tech-stack) • [Installation](#-installation) • [Architecture](#-architecture) • [Contributing](#-contributing)

</div>

---

## 📋 Overview

Extense is a personal finance management application built for Android that helps you track your income, expenses, manage monthly budgets, and achieve your financial goals. With an intuitive Material Design interface and smart budget alerts, staying on top of your finances has never been easier.

## ✨ Features

### 💵 Financial Tracking
- **Real-time Balance Updates** - Track your current account balance with every transaction
- **Income & Expense Management** - Easy entry for both income and expense transactions
- **Monthly Budget System** - Set and modify monthly spending limits

### 🎯 Smart Features
- **Financial Goal Setting** - Define savings goals and track progress percentage
- **Budget Alerts** - Three-tier alert system:
  - 🚨 **Red Alert** - Budget exceeded
  - ⚠️ **Orange Warning** - Less than 20% budget remaining
  - 👍 **Blue Confirmation** - Healthy spending

### 📊 Reports & Analytics
- **Financial Reports** - Generate detailed reports by period
- **Budget Analysis** - View spending vs. budget with remaining amounts
- **Income Calculation** - Automatic income tracking based on balance and expenses

## 🛠️ Tech Stack

- **Language:** Kotlin
- **Minimum SDK:** 24 (Android 7.0)
- **Target SDK:** 36
- **UI Framework:** Material Design Components
- **Architecture:** Activity-based MVC pattern

### Dependencies
```gradle
- Material Design Components 1.12.0
- AndroidX Core KTX
- AndroidX AppCompat
- ConstraintLayout
- JUnit (Testing)
- Espresso (UI Testing)
```

## 📱 App Structure

### Main Activities

1. **MainActivity** - Dashboard & Overview
   - Displays balance, budget, and expenses
   - Navigation hub to other features
   - Goal progress tracking
   - Budget modification dialog

2. **AddTransaction** - Transaction Entry
   - Add income or expense
   - Input validation
   - Checkbox-based transaction type selection

3. **Goal** - Financial Goal Setting
   - Set goal name and target amount
   - Edit existing goals
   - Input validation

4. **Rapport** - Reports & Analytics
   - Generate financial reports
   - View budget status
   - Period-based reporting

## 🎨 Concept Map

For a visual representation of the app architecture, check out the [interactive concept map](./extense-app-concept-map.html).

## 📥 Installation

### Prerequisites
- Android Studio Arctic Fox or later
- JDK 11 or higher
- Android SDK 36

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/extense-app.git
   cd extense-app
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on emulator or device**
   - Connect your Android device or start an emulator
   - Click "Run" in Android Studio

## 🚀 Usage

### Adding Transactions
1. Tap the **"Ajouter Transaction"** button on the main screen
2. Enter the amount
3. Select transaction type (Income or Expense)
4. Tap **"Confirmer"** to save

### Setting a Budget
1. Tap on the budget display on the main screen
2. Enter your desired monthly budget
3. Tap **"Enregistrer"** to save

### Setting Financial Goals
1. Tap the **"Objectif"** button
2. Enter goal name (e.g., "Vacation Fund")
3. Enter target amount
4. Tap **"Confirmer"** to track progress

### Viewing Reports
1. Tap **"Voir Rapport"** on the main screen
2. Select a reporting period
3. Tap **"Générer"** to view financial summary

## 🏗️ Architecture

The app follows a simple Activity-based MVC architecture:

- **Model:** Data classes and state management through activity variables
- **View:** XML layouts with Material Design components
- **Controller:** Activity classes handling business logic and user interactions

### Data Flow
- Activities communicate using `ActivityResultContracts`
- State is managed through instance variables
- Data is passed via Intent extras

## 🎯 Key Features Implementation

### Budget Alert System
```kotlin
if (expense > budget) {
    // Red alert - budget exceeded
} else if (remaining < budget * 0.2) {
    // Orange warning - 20% or less remaining
} else {
    // Blue confirmation - healthy spending
}
```

### Goal Progress Tracking
```kotlin
val percentage = ((balance.toDouble() / goalAmount) * 100).toInt()
// Display with emoji: "🎯 Goal Name: 75%"
```

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Future Enhancements

- [ ] Data persistence with Room database
- [ ] Multiple account support
- [ ] Category-based expense tracking
- [ ] Recurring transactions
- [ ] Export reports to PDF
- [ ] Dark mode support
- [ ] Biometric authentication
- [ ] Cloud backup integration

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👤 Author

**Molka Ben Hamida**
- Email: molka.benhamida@polytechnicien.tn
- GitHub: [@benhmidamolka](https://github.com/benhmidamolka)

## 🙏 Acknowledgments

- Material Design for the beautiful UI components
- Android documentation and community
- All contributors and testers

---

<div align="center">

**Made with ❤️ and Kotlin**

If you found this project helpful, please give it a ⭐!

</div>
