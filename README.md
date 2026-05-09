# STAF - Smart Training and Flashcard Formation System

A comprehensive Android mobile application designed to help users learn and memorize information through intelligent flashcard-based training and examination systems. Built as part of a Bachelor's final project.

## Overview

STAF is an educational Android application that provides a structured approach to learning through:
- **Flashcard Management**: Organize words/concepts into fields and subfields
- **Interactive Examinations**: Automated quiz generation with multiple-choice questions
- **Progress Tracking**: Monitor learning progress with detailed test results
- **Text-to-Speech Support**: Audio pronunciation of terms during study and exams
- **Custom UI Framework**: Richly customized Android UI components for enhanced user experience
- **Persistent Storage**: Local database for offline access to learning materials

## Features

### 📚 Core Modules

#### 1. **Main Module**
- Splash screen for app initialization
- Home page with navigation drawer
- Settings management
- Help and About sections
- Home screen widget support for quick access
- Custom application controller

#### 2. **Education Management**
- Browse and organize educational content
- Hierarchical structure: Fields → Subfields → Words
- Tab-based interface for easy navigation through different fields
- Expandable lists for viewing subfields and their contents
- Support for educational metadata (English/Persian descriptions, URLs)

#### 3. **Examination System**
- Automated random exam generation from flashcards
- Multiple-choice questions with 4 options
- Interactive flashcard interface (flip between front and back)
- Real-time progress counter (e.g., "Question 5/10")
- Smart scoring algorithm that weighs answers:
  - Choice 1: No points
  - Choice 2: 1 point
  - Choice 3: 2 points
  - Choice 4: 3 points (full credit)
- Comprehensive results tracking and display
- Exam history management

#### 4. **Text-to-Speech (TTS)**
- Integrated TTS service for audio pronunciation
- Support for English language with locale configuration
- Event-driven architecture (startup listeners, state listeners)
- Graceful handling of unavailable TTS language data
- Widget-based TTS integration for audio feedback during exams

#### 5. **Database & Storage**
- **Realm Database** for local data persistence
- Data models:
  - **Word**: Flashcard items with titles, descriptions (English/Persian), URLs, and learning state
  - **Field**: Main educational categories
  - **Subfield**: Subcategories within fields
  - **TestResult**: Exam performance metrics
- Query helpers for efficient data retrieval
- Support for random word selection for exam generation

#### 6. **Helper Utilities**
- Language support with RTL (Right-to-Left) awareness
- JSON parsing for data import
- Device detection and information
- Custom font management with caching
- String manipulation utilities
- Message logging system
- Asset loading and management

#### 7. **Custom UI Framework**
- **Custom Widgets**: MyButton, MyCheckBox, MyTextView, MyTabLayout, MyLinearLayout
- **Page Layouts**: Base page classes (Page, HomePage, SimplePage) with common functionality
- **GUI Helper**: Centralized UI component management
- Font customization with support for custom typefaces
- Responsive design with multi-screen support

#### 8. **Web Crawler**
- Data scraping utilities for populating flashcards
- JSON output format
- Organized data by subject categories (Art, Biology, Chemistry, Computing, Engineering, Games, Legal, etc.)

### 🎯 Learning States

Words progress through learning states:
- **Not Started** (0)
- **Being Studied** (1)
- **Being Studied - Pending** (2)
- **Finished** (3)

Subfields track their progress state:
- **Not Started**
- **Being Studied**
- **Finished**

## Technical Stack

### Languages & Frameworks
- **Language**: Java
- **Platform**: Android (API Level 14+)
- **Build System**: Gradle

### Key Dependencies
- **Database**: Realm (v2.0.1)
- **UI**: Android Support Library (v24.2.0, v24.2.1)
  - Support v4
  - Design library
  - AppCompat v7
- **Build Tools**: Android Gradle Plugin (v2.2.2)

### Architecture

The project follows a modular MVC-inspired architecture:

```
STAF/
├── app/                          # Main application module
│   ├── src/main/
│   │   ├── java/com/iust/staf/
│   │   │   ├── main/             # Application entry point, home screen, services
│   │   │   ├── management/       # Education content management
│   │   │   ├── examination/      # Test/exam functionality
│   │   │   └── helper/           # Utilities and support classes
│   │   │       ├── storage/      # Database and file storage
│   │   │       ├── simple/       # Simple helper utilities
│   │   │       └── UI/           # Custom UI components and pages
│   │   ├── res/                  # Android resources (layouts, drawables, values)
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── tts/                          # Text-to-Speech module (Android library)
│   ├── src/main/java/com/iust/tts/
│   │   ├── TTS.java             # Main TTS wrapper
│   │   └── helper/              # TTS event listeners and utilities
│   └── build.gradle
├── webCrawler/                   # Web data scraping utilities
│   └── output/                   # Generated JSON data files
├── build.gradle                  # Project-level gradle configuration
├── settings.gradle              # Gradle module configuration
└── gradle/                       # Gradle wrapper
```

### Project Structure Details

**app/src/main/java/com/iust/staf/**
- `main/`: Core application components (activities, services, widgets)
- `management/`: Education content management UI and controllers
- `examination/`: Exam management and execution logic
- `helper/`: Cross-cutting concerns and utilities
  - `storage/`: Realm database models and helpers
  - `simple/`: Utility classes
  - `UI/`: Custom Android UI components

**Key Classes**

| Class | Purpose |
|-------|---------|
| `MainActivity` | App home screen with navigation buttons |
| `ExamManager` | Orchestrates exam flow and scoring |
| `EducationManagementActivity` | Browse and manage learning content |
| `TTSService` | Android service for text-to-speech |
| `Db` / `DbQueryHelper` | Database management and queries |
| `Word`, `Field`, `Subfield`, `TestResult` | Core data models |
| `ExaminatorActivity` | Exam execution UI |
| `ExamResultActivity` | Results display and history |

## Getting Started

### Prerequisites
- Android Studio 2.2+ or Android SDK tools
- Java Development Kit (JDK) 7+
- Android SDK API Level 24 (Android 7.0)
- Gradle 2.14+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/STAF.git
   cd STAF
   ```

2. **Build the project**
   ```bash
   ./gradlew build
   ```

3. **Run on Android device/emulator**
   ```bash
   ./gradlew installDebug
   ```
   Or use Android Studio to build and run directly.

### Building from Android Studio
1. Open Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to the STAF directory
4. Click "Open"
5. Let Gradle sync complete
6. Press `Shift + F10` to run on a connected device or emulator

## Usage

### For Students/Learners

1. **Start the App**: Launch STAF from your device home screen
2. **Browse Content**: Tap "Start Examination" to see available learning fields
3. **Take Exams**: 
   - Select a subfield
   - Review exam information
   - Answer questions by flipping flashcards
   - Choose from 4 options for each question
4. **Track Progress**: View exam results and historical performance
5. **Use Audio**: Tap the speaker icon during exams to hear pronunciations

### For Administrators/Teachers

1. **Manage Content** (Education Management):
   - Browse organized fields (Art, Biology, Chemistry, etc.)
   - View subfields and words in each category
2. **Add/Import Data**: Use the web crawler tool to populate content from Wikipedia or other sources

## Database Schema

### Realm Models

**Word/RealmWord**
```
- title: String (unique)
- englishDescription: String
- link: String
- persianDescription: String (for RTL languages)
- linkPersian: String
- englishDescriptionLong: String
- subFieldName: String (foreign key)
- state: int (0-3, learning state)
- wordState: int
- dateAdded: Date
```

**Field/RealmField**
```
- title: String (unique)
- persianTitle: String
- subfieldsList: RealmList<RealmSubfield>
```

**Subfield/RealmSubfield**
```
- name: String (unique)
- realName: String (display name)
- wordsList: RealmList<RealmWord>
- state: int (0-3, learning state)
- field: RealmField (foreign key)
```

**TestResult/RealmTestResult**
```
- date: Date
- result: int (score as percentage)
- questionCount: int
- answersCount1: int (option 1 selections)
- answersCount2: int (option 2 selections)
- answersCount3: int (option 3 selections)
- answersCount4: int (option 4 selections)
- subfield: String (reference)
```

## Configuration

### Application Settings
- Minimum SDK: API Level 14 (Android 4.0 - Ice Cream Sandwich)
- Target SDK: API Level 24 (Android 7.0 - Nougat)
- Database: Realm (stored as `mainDB`)

### Supported Languages
- English (UI and content)
- Persian/Farsi (content)
- RTL support for Persian content

## Features in Detail

### Exam Scoring Algorithm

The system uses a weighted scoring approach:

```
Score = ((count_option2 + count_option3*2 + count_option4*3) / (total_questions * 3)) * 100
```

This encourages selecting the most correct answer (option 4) while giving partial credit for partially correct answers.

### Text-to-Speech Integration

The TTS module provides:
- Automatic pronunciation of terms
- Support for locale-specific voice settings
- Graceful handling of missing language data
- Event notifications (on start, on done, on error)

### Widget Support

Home screen widget shows:
- Quick access to main features
- TTS playback controls
- Real-time updates during exams

## Development

### Project Structure for Developers

The modular architecture allows independent development:

**Core App Module** (`app/`)
- Contains main UI and application logic
- Depends on TTS module

**TTS Module** (`tts/`)
- Standalone Android library
- Can be used independently in other projects
- Handles all text-to-speech functionality

**Web Crawler** (`webCrawler/`)
- Data population tool
- Generates JSON import files

### Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Code Style

- Follow Android best practices
- Use meaningful variable and method names
- Add comments for complex logic
- Organize imports properly

## Known Limitations

- Fixed to 10 questions per exam (configurable via `EXAM_QUESTION_COUNT` constant)
- English-only TTS support (extendable to other languages)
- Requires active database initialization on app startup
- Web crawler is a separate utility (not integrated into app UI)

## Future Enhancements

- Support for multiple languages in exams
- Cloud synchronization of progress
- Spaced repetition algorithm for optimal learning
- Analytics and detailed learning statistics
- Android Material Design UI modernization (currently on older design patterns)
- Offline content packages for different subjects

## Troubleshooting

### App Crashes on Startup
- Clear app data: Settings → Apps → STAF → Clear Data
- Reinstall the application

### TTS Not Working
- Ensure device has Google Text-to-Speech engine installed
- Check in System Settings → Language & Input → Text-to-Speech

### Exam Questions Not Loading
- Verify content is loaded in database
- Check that subfield exists in database
- Restart the application

### Build Failures
```bash
# Clean and rebuild
./gradlew clean build

# If gradle wrapper issues occur
gradle clean build
```

## License

This project is provided for educational purposes as a bachelor's final project. Please update this with your chosen license (MIT, Apache 2.0, GPL, etc.).

## Contributors

**Author**: [Your Name]  
**Institution**: Iran University of Science and Technology (IUST)  
**Project Type**: Bachelor's Final Project

## References

- [Android Developer Documentation](https://developer.android.com/)
- [Realm Java Documentation](https://realm.io/docs/java/)
- [Material Design Guidelines](https://material.io/design/)
- [Gradle Build System](https://gradle.org/guide/)

## Acknowledgments

- Iran University of Science and Technology for academic guidance
- Open source community for libraries and tools used

## Contact

For questions or suggestions regarding this project, please contact or create an issue in the repository.

---

**Last Updated**: May 2026  
**Version**: 1.0  
**Status**: Released as Open Source

