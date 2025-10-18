## 🧭 **README.md**

# 🚛 TruckLagbe Mobile Automation Project

This repository contains an **end-to-end mobile automation test suite** for the **TruckLagbe Android app**, built using **Appium**, **Java**, **TestNG**, and **Allure Reports**.
The suite automates key user journeys including **Onboarding**, **Login**, **Trip Creation**, **Trip Cancellation**, and **Logout**.

---

## 🧰 **Tech Stack**

| Component             | Tool / Version           | Purpose                                        |
| --------------------- | ------------------------ | ---------------------------------------------- |
| **Language**          | Java 17                  | Test implementation                            |
| **Build Tool**        | Maven                    | Dependency management & test execution         |
| **Test Framework**    | TestNG                   | Test structure, assertions, parallel execution |
| **Mobile Framework**  | Appium Java Client 9.2.2 | Android automation driver                      |
| **Reporting**         | Allure 2.27.0            | Detailed HTML reports with screenshots         |
| **Device Automation** | UiAutomator2             | Native Android UI automation backend           |

---

## 📁 **Project Structure**

```
TruckLagbe/
├── base/
│   └── BaseTest.java           # Initializes Appium driver, handles teardown & screenshots
├── pages/
│   ├── OnboardingPage.java     # Handles onboarding screen validation
│   ├── LoginPage.java          # Google login and language selection
│   ├── HomePage.java           # Navigation to Trip & Profile
│   ├── TripPage.java           # Trip creation, confirmation & cancellation
│   └── ProfilePage.java        # Handles logout flow
├── tests/
│   ├── OpenAppTest.java        # Onboarding flow verification
│   ├── LoginTest.java          # Login verification
│   └── TripTest.java           # Full trip creation & cancellation flow
├── screenshots/                # Captured screenshots (auto-cleaned before each run)
├── target/
│   └── allure-results/         # Allure report data
└── resources/
    └── testng.xml              # Test suite definition
```

---

## ⚙️ **Prerequisites**

Before running the tests, ensure you have the following installed and configured:

1. **Java JDK 17+**

   ```bash
   java -version
   ```

2. **Apache Maven**

   ```bash
   mvn -v
   ```

3. **Node.js and Appium Server**

   ```bash
   npm install -g appium
   appium -v
   ```

4. **Android SDK & Platform Tools**

    * Make sure `adb` is available in your PATH.
    * Enable **Developer Mode** and **USB Debugging** on your Android device.
    * Confirm connectivity:

      ```bash
      adb devices
      ```

5. **Allure Commandline (for reports)**

   ```bash
   npm install -g allure-commandline
   ```

---

## 🔧 **Setup Instructions**

### 1. Clone the Repository

```bash
git clone https://github.com/raisur-rahman/Truck-Lagebe-Evaluation.git
```

### 2. Install Dependencies

```bash
mvn clean install
```

### 3. Configure Appium Device Info (Optional)

You can override environment variables or edit them in `BaseTest.java`:

```bash
set DEVICE_NAME=Samsung Galaxy Device
set DEVICE_UDID=R58TA0G65VM
set APPIUM_SERVER=http://127.0.0.1:4723/
set APP_PACKAGE=tg.truckuser
set APP_ACTIVITY=tg.truckuser.MainActivity
```

---

## ▶️ **Running the Tests**

### Option 1 — Run via IntelliJ IDEA

* Right-click `testng.xml` → **Run 'testng.xml'**

### Option 2 — Run via Maven

```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng.xml
```

This will:

* Clean previous `allure-results` and `screenshots`
* Launch Appium tests
* Generate results under `target/allure-results`

---

## 📊 **Viewing Test Reports**

After test execution:

```bash
allure serve target/allure-results
```

This will automatically open a **beautiful HTML report** in your browser showing:

* Each test step with logs
* Attached screenshots
* Pass/Fail summary
* Execution timeline

---

## 🧠 **Error Handling & Stability**

* Each action is wrapped in `try/catch` blocks for resilience.
* Explicit waits (`ExpectedConditions`) handle dynamic UI loading.
* Automatic screenshot capture on failure (integrated with Allure).
* Logs provide clear context for every user step.

---

## 🧹 **Cleanup**

To manually clear old results and screenshots before running:

```bash
rd /s /q "screenshots"
rd /s /q "target\allure-results"
```

*(This also runs automatically at test start via BaseTest.)*

---

## 🧾 **Test Coverage Summary**

| Flow               | Description                                | Class              |
| ------------------ | ------------------------------------------ | ------------------ |
| 🏁 Onboarding      | Verifies app logo and onboarding flow      | `OpenAppTest.java` |
| 🔑 Login           | Verifies English language and Google login | `LoginTest.java`   |
| 🚚 Trip Management | Creates, confirms, and cancels trip        | `TripTest.java`    |
| 🚪 Logout          | Logs out user after trip flow              | `ProfilePage.java` |

---

## 🏆 **Key Highlights**

* ✅ Full Page Object Model (POM)
* ✅ Reusable BaseTest with screenshot + driver setup
* ✅ Dynamic waits for UI synchronization
* ✅ Allure-integrated reporting with visual evidence
* ✅ Clean test structure aligned with QA best practices

---

## 👤 **Author**

**Raisur Rahman**
*Quality Assurance Engineer*
📧 [raisurrahmann@gmail.com](mailto:raisur.dinnova+apt1@gmail.com)
