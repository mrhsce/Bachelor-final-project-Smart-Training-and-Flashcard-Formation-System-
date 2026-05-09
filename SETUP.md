# Setup & Installation Guide

Detailed instructions for setting up and running STAF on your development environment.

## Table of Contents
- [Prerequisites](#prerequisites)
- [Windows Setup](#windows-setup)
- [macOS Setup](#macos-setup)
- [Linux Setup](#linux-setup)
- [First Build](#first-build)
- [Running on Device/Emulator](#running-on-deviceemulator)
- [Troubleshooting](#troubleshooting)

## Prerequisites

Ensure you have the following installed:

### Required
- **JDK 8 or higher** - Java Development Kit
  - Test: `java -version`
  - Download: https://www.oracle.com/java/technologies/

- **Android SDK** - Android Software Development Kit
  - Minimum SDK: API 24 (Android 7.0)
  - Build tools: 24.0.2 or higher

- **Git** - Version control
  - Download: https://git-scm.com/

### Optional but Recommended
- **Android Studio 2.2+** - IDE for Android development
  - Download: https://developer.android.com/studio
- **Gradle** - Build tool (included via wrapper)

---

## Windows Setup

### 1. Install JDK

```bash
# Download from Oracle or use OpenJDK
# Set JAVA_HOME environment variable
# In Command Prompt, verify:
java -version
```

**Setting JAVA_HOME:**
1. Right-click "This PC" → Properties
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. Click "New" under System variables
5. Variable name: `JAVA_HOME`
6. Variable value: `C:\Program Files\Java\jdk-11.0.x` (adjust path)
7. Click OK

### 2. Install/Configure Android SDK

**Option A: Using Android Studio**
1. Download and install Android Studio
2. Open Android Studio
3. Go to: Tools → SDK Manager
4. Install SDK Platform API 24 or higher
5. Install Build Tools 24.0.2 or higher

**Option B: Manual Installation**
1. Download Android SDK
2. Extract to desired location (e.g., `C:\Android\sdk`)
3. Set environment variable `ANDROID_HOME` to SDK path

### 3. Clone Repository

```bash
# Using Git Bash or Command Prompt
git clone https://github.com/yourusername/STAF.git
cd STAF
```

### 4. Build Project

```bash
# Using Command Prompt or PowerShell
gradlew.bat build

# Or if Gradle is installed globally
gradle build
```

---

## macOS Setup

### 1. Install JDK

Using Homebrew (recommended):
```bash
# Install Homebrew if not already installed
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# Install JDK
brew install openjdk@11

# Set JAVA_HOME
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 11)' >> ~/.zshrc
source ~/.zshrc

# Verify
java -version
```

Or download from: https://www.oracle.com/java/technologies/

### 2. Install Android SDK

**Using Homebrew:**
```bash
# Install Android SDK
brew install android-sdk

# Set ANDROID_HOME
echo 'export ANDROID_HOME=/usr/local/share/android-sdk' >> ~/.zshrc
source ~/.zshrc
```

**Or using Android Studio:**
1. Download Android Studio from official website
2. Install and run Android Studio
3. Use SDK Manager to install required SDK versions

### 3. Clone Repository

```bash
git clone https://github.com/yourusername/STAF.git
cd STAF
```

### 4. Build Project

```bash
chmod +x gradlew
./gradlew build
```

---

## Linux Setup

### 1. Install JDK

**Ubuntu/Debian:**
```bash
sudo apt-get update
sudo apt-get install openjdk-11-jdk

# Set JAVA_HOME
echo 'export JAVA_HOME=/usr/lib/jvm/java-11-openjdk-amd64' >> ~/.bashrc
source ~/.bashrc

# Verify
java -version
```

**Fedora/RHEL:**
```bash
sudo dnf install java-11-openjdk java-11-openjdk-devel

# Set JAVA_HOME
echo 'export JAVA_HOME=/usr/lib/jvm/java-11-openjdk' >> ~/.bashrc
source ~/.bashrc
```

### 2. Install Android SDK

```bash
# Create SDK directory
mkdir -p ~/android-sdk
cd ~/android-sdk

# Download and extract Android SDK Command Line Tools
# From: https://developer.android.com/studio

# Install necessary packages
./cmdline-tools/latest/bin/sdkmanager --sdk_root=/home/user/android-sdk \
  "platform-tools" \
  "build-tools;24.0.2" \
  "platforms;android-24"

# Set ANDROID_HOME
echo 'export ANDROID_HOME=/home/user/android-sdk' >> ~/.bashrc
echo 'export PATH=$ANDROID_HOME/platform-tools:$PATH' >> ~/.bashrc
source ~/.bashrc
```

### 3. Clone Repository

```bash
git clone https://github.com/yourusername/STAF.git
cd STAF
```

### 4. Build Project

```bash
chmod +x gradlew
./gradlew build
```

---

## First Build

### Step-by-Step Build Process

1. **Navigate to project directory:**
   ```bash
   cd /path/to/STAF
   ```

2. **Clean previous builds (if any):**
   ```bash
   ./gradlew clean
   ```

3. **Build the project:**
   ```bash
   ./gradlew build
   ```

4. **Expected output:**
   ```
   > Task :app:compileDebugJava
   > Task :app:compileDebugResources
   ...
   > Task :app:assembleDebug
   
   BUILD SUCCESSFUL in Xs
   ```

### Build Variants

Build specific flavors or types:

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK (requires signing)
./gradlew assembleRelease

# Build and install to device
./gradlew installDebug

# Run specific module tests
./gradlew test
```

---

## Running on Device/Emulator

### Option 1: Android Studio

1. **Open project in Android Studio**
   - File → Open → Select STAF directory

2. **Create or connect device**
   - AVD Manager (for emulator) or connect physical device via USB

3. **Run the app**
   - Click "Run" button or press `Shift + F10`

4. **Select deployment target**
   - Choose emulator or device
   - Click OK

### Option 2: Command Line

1. **List available devices:**
   ```bash
   adb devices
   ```

2. **Install and run:**
   ```bash
   # Install debug app
   ./gradlew installDebug

   # Launch app
   adb shell am start -n com.iust.staf/.main.view.activitys.MainActivity
   ```

### Option 3: Direct APK Installation

1. **Build APK:**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Locate APK:**
   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

3. **Install on device:**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### Creating Android Emulator

1. **Open Android Studio**
2. Go to: Tools → AVD Manager
3. Click "Create Virtual Device"
4. Choose device (e.g., Pixel 3)
5. Select API level 24 or higher
6. Complete setup

---

## Troubleshooting

### Build Failures

**Error: SDK location not found**
```bash
# Create local.properties file
echo "sdk.dir=/path/to/android/sdk" > local.properties
```

**Error: Gradle version incompatibility**
```bash
# Use the provided gradle wrapper
./gradlew build
# Don't use global gradle with this project
```

**Error: Build tools not found**
```bash
# Install specific build tools
# Using Android Studio SDK Manager or command line
sdkmanager "build-tools;24.0.2"
```

### Runtime Issues

**App crashes on startup:**
```bash
# Clear app data
adb shell pm clear com.iust.staf

# Reinstall
./gradlew installDebug
```

**TTS not working:**
- Ensure device has Google Play Services installed
- Go to system Settings → Language & Input → Text-to-Speech
- Verify Google Text-to-Speech engine is installed

**Database corruption:**
```bash
# Clear app data and cache
adb shell pm clear com.iust.staf
```

### Device Connection Issues

**Device not showing in `adb devices`:**
```bash
# Restart adb server
adb kill-server
adb start-server

# Check USB debugging is enabled on device
# Device → Settings → Developer Options → USB Debugging (toggle ON)

# Verify USB connection
adb devices
```

**Multiple devices connected:**
```bash
# Specify device in command
adb -s device_serial install app/build/outputs/apk/debug/app-debug.apk

# Or use Android Studio device selector
```

### IDE Issues (Android Studio)

**Gradle sync failure:**
1. Click "Sync Now" on notification
2. If persists: File → Sync Project with Gradle Files
3. Or: ./gradlew --refresh-dependencies build

**Gradle daemon issues:**
```bash
# Stop gradle daemon
./gradlew --stop

# Rebuild
./gradlew build
```

---

## Development Workflow

### Typical Development Cycle

1. **Make code changes**
2. **Build project:**
   ```bash
   ./gradlew build
   ```
3. **Install to device:**
   ```bash
   ./gradlew installDebug
   ```
4. **Test changes**
5. **View logs:**
   ```bash
   adb logcat
   ```
6. **Commit changes:**
   ```bash
   git add .
   git commit -m "Description of changes"
   git push origin feature-branch
   ```

### Useful Commands

```bash
# Clean and full rebuild
./gradlew clean build

# Use daemon for faster builds
./gradlew --daemon build

# Disable daemon
./gradlew --no-daemon build

# Build with specific verbosity
./gradlew build --info
./gradlew build --debug

# Profile build
./gradlew build --profile

# View Gradle properties
./gradlew properties

# Run tests
./gradlew test

# Check for dependency vulnerabilities
./gradlew dependencyCheck

# Generate dependency report
./gradlew dependencies
```

---

## Environment Verification

Run this script to verify your setup:

### macOS/Linux:
```bash
#!/bin/bash
echo "=== STAF Setup Verification ==="
echo "Checking Java..."
java -version
echo "Checking Android SDK..."
echo "ANDROID_HOME: $ANDROID_HOME"
echo "Checking Gradle..."
./gradlew --version
echo "=== All checks complete ==="
```

### Windows (Command Prompt):
```batch
@echo off
echo === STAF Setup Verification ===
echo Checking Java...
java -version
echo Checking Android SDK...
echo ANDROID_HOME: %ANDROID_HOME%
echo Checking Gradle...
gradlew.bat --version
echo === All checks complete ===
```

---

## Next Steps

Once setup is complete:

1. **Read the main README.md** - Understand project features
2. **Review ARCHITECTURE.md** - Learn project structure
3. **Check CONTRIBUTING.md** - Understand contribution process
4. **Start developing** - Make your first changes

---

## Getting Help

If you encounter issues not covered here:

1. Check existing GitHub issues
2. Review build error messages carefully
3. Check Android Studio logs: View → Tool Windows → logcat
4. Post a new GitHub issue with:
   - Your system information
   - Build error output
   - Steps to reproduce

---

**Happy coding! Welcome to the STAF project.**

