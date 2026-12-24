# 🧠 QUIZ ARENA – Interactive Mobile Quiz App

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white)
![XML](https://img.shields.io/badge/UI-XML-orange)

QUIZ ARENA is a beginner-friendly Android quiz app built with Kotlin and XML. The user answers five multiple-choice questions, gets instant feedback on each answer and sees a final score. It was built for the Trainlyze Android Development internship (Project 02).

## 🎯 Objective

- Build a multi-screen Android app
- Connect XML layouts with Kotlin code
- Handle button clicks and update the screen
- Pass data between activities using Intents

## 📱 Screenshots

| Start | Question | Result |
|:---:|:---:|:---:|
| <img src="screenshots/start.png" width="220"> | <img src="screenshots/quiz.png" width="220"> | <img src="screenshots/result.png" width="220"> |

## ✨ Features

- **Start screen** with app title, description and Start Quiz button
- **Five questions**, each with four options
- **Instant feedback:** green for correct, red for wrong
- **Answer lock:** options are disabled after one selection
- **Progress bar** and question counter
- **Score card** with a message based on the score
- **Retry** option to play again

## 🔄 App Flow

```mermaid
flowchart TD
    A[Start Screen] --> B[Show Question]
    B --> C[Select an Option]
    C --> D[Show Green or Red]
    D --> E{Last question?}
    E -->|No| B
    E -->|Yes| F[Score Card]
    F -->|Retry Quiz| B
```

## 📂 Folder Structure

```text
InteractiveQuiz/
├── app/
│   ├── src/main/
│   │   ├── java/com/pycompany/interactivequiz/
│   │   │   ├── MainActivity.kt        # Start screen logic
│   │   │   ├── QuizActivity.kt        # Questions and scoring
│   │   │   └── ResultActivity.kt      # Final score
│   │   ├── res/layout/
│   │   │   ├── activity_main.xml      # Start screen design
│   │   │   ├── activity_quiz.xml      # Quiz screen design
│   │   │   └── activity_result.xml    # Result screen design
│   │   └── AndroidManifest.xml        # Registers activities
│   └── build.gradle.kts               # App build settings
├── build.gradle.kts                   # Project build settings
└── settings.gradle.kts                # Project modules
```

## 🛠️ Tech Used

| Tool | Purpose |
|---|---|
| Kotlin | App logic |
| XML | Screen layouts |
| AppCompat | Base activity support |
| Android Studio | Writing, running and testing |
| Gradle | Building the APK |

## 📖 Code Explanation

### MainActivity.kt
Loads the start screen. When **Start Quiz** is clicked, an `Intent` opens `QuizActivity`.

### QuizActivity.kt
- A `data class Question` holds the question text, options and correct answer index.
- `showQuestion()` updates the text, buttons and progress bar.
- `checkAnswer()` locks the options, colors them and increases the score if correct.
- After the last question, the score is sent to `ResultActivity`.

### ResultActivity.kt
Reads the score from the `Intent` and shows it with a message:

| Score | Message |
|---|---|
| 5 | Excellent! |
| 3 – 4 | Good job! |
| 0 – 2 | Try again! |

## 🚀 How to Build and Run

1. Clone the project:
   ```bash
   git clone https://github.com/pugazh-ppk/InteractiveQuiz.git
   ```
2. Open the folder in Android Studio.
3. Wait for the Gradle sync to finish.
4. Select an emulator (API 35) or an Android phone.
5. Click **Run ▶**.

## 🔮 Future Improvements

- Timer for each question
- More categories and questions
- Shuffle questions and options
- Save the high score
