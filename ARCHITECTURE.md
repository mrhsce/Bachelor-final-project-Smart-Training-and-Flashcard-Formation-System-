# Architecture Overview

## Project Structure

STAF follows a modular Android architecture with clear separation of concerns:

```
STAF/
├── app/                              # Main Application Module
│   ├── src/main/
│   │   ├── java/com/iust/staf/
│   │   │   ├── main/
│   │   │   │   ├── view/
│   │   │   │   │   ├── activitys/    # Main activities (MainActivity, SettingActivity, etc.)
│   │   │   │   │   ├── TTSService.java
│   │   │   │   │   ├── WidgetProvider.java
│   │   │   │   │   └── WidgetHandler.java
│   │   │   │   ├── model/
│   │   │   │   │   └── items/        # Data model items
│   │   │   │   └── controler/
│   │   │   │       ├── StafApplication.java
│   │   │   │       ├── adapters/
│   │   │   │       └── Tags.java
│   │   │   ├── management/           # Education Content Management
│   │   │   │   ├── view/
│   │   │   │   │   ├── EducationManagementActivity.java
│   │   │   │   │   └── FieldTab.java
│   │   │   │   └── controller/
│   │   │   │       ├── ManagementExpandableListAdapter.java
│   │   │   │       └── ManagementPageAdapter.java
│   │   │   ├── examination/          # Exam & Test System
│   │   │   │   ├── view/
│   │   │   │   │   ├── ExaminatorActivity.java
│   │   │   │   │   ├── SubfieldSelectionActivity.java
│   │   │   │   │   └── ExamResultActivity.java
│   │   │   │   ├── model/
│   │   │   │   │   └── ExamPageUI.java
│   │   │   │   └── controller/
│   │   │   │       ├── ExamManager.java
│   │   │   │       ├── ExaminationExpandableListAdapter.java
│   │   │   │       └── ResultsListAdapter.java
│   │   │   └── helper/               # Cross-cutting Utilities
│   │   │       ├── storage/
│   │   │       │   ├── database/
│   │   │       │   │   ├── models/   # Realm models
│   │   │       │   │   │   ├── word/
│   │   │       │   │   │   ├── field/
│   │   │       │   │   │   ├── subfield/
│   │   │       │   │   │   └── testResult/
│   │   │       │   │   └── controller/
│   │   │       │   │       ├── Db.java
│   │   │       │   │       ├── DbQueryHelper.java
│   │   │       │   │       └── DbManipulationHelper.java
│   │   │       │   ├── AssetHelper.java
│   │   │       │   └── SimpleDB.java
│   │   │       ├── simple/           # General utilities
│   │   │       │   ├── LanguageHelper.java
│   │   │       │   ├── StringHelper.java
│   │   │       │   ├── JsonParser.java
│   │   │       │   ├── Device.java
│   │   │       │   ├── CustomFontHelper.java
│   │   │       │   ├── Helper.java
│   │   │       │   ├── FontCache.java
│   │   │       │   └── MessageHelper.java
│   │   │       └── UI/               # Custom UI Framework
│   │   │           ├── GUI.java
│   │   │           ├── widgets/      # Custom widgets
│   │   │           │   ├── MyButton.java
│   │   │           │   ├── MyCheckBox.java
│   │   │           │   ├── MyTextView.java
│   │   │           │   ├── MyTabLayout.java
│   │   │           │   └── MyLinearLayout.java
│   │   │           └── pages/        # Base page layouts
│   │   │               ├── Page.java
│   │   │               ├── HomePage.java
│   │   │               └── SimplePage.java
│   │   ├── res/                      # Android Resources
│   │   │   ├── layout/               # Activity & Fragment layouts
│   │   │   ├── drawable/             # Vector drawables
│   │   │   ├── values/               # Strings, colors, dimensions
│   │   │   ├── menu/                 # Option menus
│   │   │   ├── mipmap/               # App icons
│   │   │   └── xml/                  # Widget configurations
│   │   └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── tts/                              # Text-to-Speech Library Module
│   ├── src/main/java/com/iust/tts/
│   │   ├── TTS.java                 # Main TTS wrapper
│   │   └── helper/
│   │       ├── TTSHelper.java
│   │       ├── TTSStartupListener.java
│   │       ├── TTSStateListener.java
│   │       ├── LangDataInstallReceiver.java
│   │       └── NotSupportLangException.java
│   ├── build.gradle
│   └── proguard-rules.pro
├── webCrawler/                       # Data Population Tool
│   ├── wikipedia_links.json
│   └── output/                       # Generated data files
├── gradle/                           # Gradle Wrapper
├── build.gradle                      # Root build config
├── settings.gradle                   # Module configuration
├── gradle.properties                 # Gradle properties
├── README.md                         # Project documentation
├── CONTRIBUTING.md                   # Contribution guidelines
├── CODE_OF_CONDUCT.md                # Community guidelines
├── LICENSE                           # MIT License
└── CHANGELOG.md                      # Version history
```

## Component Architecture

### 1. Activities (View Layer)

**Main Activities:**
- `SplashScreen`: App initialization
- `MainActivity`: Home screen with navigation
- `SettingActivity`: App settings
- `HelpActivity`: Help documentation
- `AboutActivity`: About information
- `EducationManagementActivity`: Browse content
- `SubfieldSelectionActivity`: Select exam subfield
- `ExaminatorActivity`: Conduct exam
- `ExamResultActivity`: Display results

**Base Activity Classes:**
- `HomePage`: Base for home-like screens
- `SimplePage`: Base for regular content screens

### 2. Services

- `TTSService`: Background service for text-to-speech
  - Handles text-to-speech initialization
  - Manages speech playback
  - Notifies widget on completion

### 3. Data Models

**Core Entities:**
```java
// Represented by Realm models for persistence

Word
├── title: String
├── englishDescription: String
├── persianDescription: String
├── link: String
├── linkPersian: String
├── englishDescriptionLong: String
├── subFieldName: String
├── state: int (0=Not Started, 1=Studying, 2=Pending, 3=Finished)
└── dateAdded: Date

Field
├── title: String
├── persianTitle: String
└── subfieldsList: List<Subfield>

Subfield
├── name: String
├── realName: String
├── state: int
├── wordsList: List<Word>
└── field: Field

TestResult
├── date: Date
├── result: int (0-100 percentage)
├── questionCount: int
├── answersCount1-4: int (answer distribution)
└── subfield: String (reference)
```

### 4. Controllers/Managers

**Business Logic:**
- `ExamManager`: Orchestrates exam flow, scoring, progression
- `DbManipulationHelper`: CRUD operations on database
- `DbQueryHelper`: Complex queries and data retrieval
- `ManagementExpandableListAdapter`: Displays hierarchical content
- `ManagementPageAdapter`: Tab pagination

### 5. Helper Utilities

**Storage Helpers:**
- `Db`: Realm database initialization and configuration
- `DbQueryHelper`: Query operations
- `DbManipulationHelper`: Insert/update/delete operations
- `AssetHelper`: Asset file management
- `SimpleDB`: SharedPreferences wrapper

**UI Helpers:**
- `GUI`: Centralized UI component management
- `CustomFontHelper`: Font loading and caching
- `FontCache`: Font caching mechanism

**General Helpers:**
- `Helper`: General utility methods
- `MessageHelper`: Logging and message display
- `LanguageHelper`: Language and RTL support
- `Device`: Device information
- `StringHelper`: String manipulation
- `JsonParser`: JSON parsing

### 6. Widgets

**Custom Widgets:**
- `MyButton`: Customized button with fonts
- `MyTextView`: Customized text view
- `MyCheckBox`: Customized checkbox
- `MyTabLayout`: Customized tab layout
- `MyLinearLayout`: Customized linear layout

**Widget Provider:**
- `WidgetProvider`: Home screen widget definition
- `WidgetHandler`: Widget event handling and updates

### 7. TTS Module

**Components:**
- `TTS`: Main wrapper around Android TextToSpeech
- `TTSStartupListener`: Lifecycle callbacks for initialization
- `TTSStateListener`: Callbacks for speak start/done/error
- `LangDataInstallReceiver`: Broadcast receiver for language data
- `TTSHelper`: Utility methods for TTS operations
- `NotSupportLangException`: Custom exception for unsupported languages

## Data Flow

### Exam Flow
```
SubfieldSelectionActivity
    ↓
ExaminatorActivity (receives selected subfield)
    ↓
ExamManager.examDeclaration()
    ├→ Load random questions: DbQueryHelper.getRandomWordsFromSubfield()
    ├→ Initialize TestResult
    └→ Display exam info
    ↓
ExamManager.examInitialization()
    └→ Display first question
    ↓
ExamManager.askQuestion()
    ├→ Display flashcard front (question)
    ├→ Wait for user flip
    ├→ Display flashcard back (answer options)
    ├→ Wait for user selection
    ├→ Record answer: TestResult.incrementResponseCount()
    └→ Repeat until all questions answered
    ↓
ExamManager.examFinalizeSuccessfully()
    ├→ Calculate score: TestResult.finalizeTestResult()
    ├→ Save to DB: TestResult.saveToDb()
    └→ Display ExamResultActivity
```

### Database Initialization
```
Application.onCreate()
    ↓
Db.getDB()
    ├→ Realm.init(context)
    ├→ Create RealmConfiguration
    └→ Return Realm instance
    ↓
DbQueryHelper / DbManipulationHelper
    └→ Perform queries or modifications
```

### TTS Flow
```
User taps speaker button
    ↓
ExamManager.examPageUI.getTTSButton().setOnClickListener()
    ↓
TTSService.Speak(context, text)
    ├→ Start TTSService
    └→ Pass text intent extra
    ↓
TTSService.onStartCommand()
    ├→ Extract text
    ├→ Check TTS initialized
    └→ Call tts.speak()
    ↓
TTS wrapper:
    ├→ onStart() callback
    ├→ Speak audio
    └→ onDone() or onError() callback
    ↓
SendActionFinishSpeak()
    └→ Notify WidgetProvider
```

## Design Patterns Used

1. **MVC (Model-View-Controller)**
   - Models: Realm entity classes
   - Views: Activities and Fragments
   - Controllers: Manager and Adapter classes

2. **Service Locator**
   - `Db.getDB()` - Single database instance
   - `GUI` - Centralized UI component access
   - `Helper` - General utility access

3. **Adapter Pattern**
   - List adapters for different UI components
   - Database abstraction layer

4. **Observer Pattern**
   - TTS listeners (startup, state)
   - Database observers

5. **Singleton Pattern**
   - Realm database instance
   - Application context in Helper

6. **Strategy Pattern**
   - Different exam scoring strategies possible
   - Customizable UI widgets

## Threading Model

- **Main Thread**: All UI operations
- **Background**: Database queries, heavy computations
- **Services**: TTSService runs in separate process for TTS operations

## Extensibility Points

1. **Add new fields**: Extend Field/Subfield models in database
2. **New exam types**: Create new exam mode controllers extending ExamManager
3. **Custom scoring**: Modify TestResult.finalizeTestResult() logic
4. **Additional languages**: Add language support in LanguageHelper, extend TTS module
5. **More UI customization**: Extend base widget classes or Page classes

## Security Considerations

- Database encryption: Can be added to Realm configuration
- Input validation: Needed for user-generated content
- API keys: Store in secure manner if integrating web services
- Permissions: Properly managed in AndroidManifest.xml

