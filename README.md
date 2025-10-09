# TicTacToe (Android)

A clean, native **Android** implementation of the classic Tic‑Tac‑Toe game built with **Java** and **XML layouts**.  
It features a responsive 3×3 grid, turn-based play, win/draw detection, and a reset button — all with a minimal, easy-to-read codebase.

---

## Features

- 3×3 grid with large, touch-friendly buttons
- Alternating turns between **X** and **O**
- **Win** detection across rows, columns, and diagonals
- **Draw** detection after 9 moves
- **Reset** button to start a fresh game
- Status banner showing whose turn it is or who won
- Lightweight: no external libraries

---

## Tech Stack

| Component | Technology |
|----------:|------------|
| Language | Java |
| UI | XML (LinearLayout + nested horizontal rows) |
| IDE | Android Studio (Gradle Kotlin DSL) |
| Min SDK | 24 |
| Target/Compile SDK | 36 |
| Build System | Gradle |

---

## Project Structure

```
TicTacToe-master/
├── app/
│   ├── build.gradle.kts
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/com/example/tictactoe/MainActivity.java
│   │   │   └── res/layout/activity_main.xml
├── build.gradle.kts
└── settings.gradle.kts
```

---

## Getting Started

### Prerequisites
- **Android Studio Giraffe+** (or newer)
- **JDK 11** (Project uses Java 11 compatibility)
- Android SDK Platforms up to **API Level 36**

### Installation & Run

1. Open the project in **Android Studio**  
2. Let **Gradle** sync  
3. Select an emulator or device (Android 7.0+)  
4. Press **Run ▶** to install and launch

---

## Gameplay & Logic

Core logic in `MainActivity.java`:

- `board: char[9]` holds the state (`'X'`, `'O'`, or `' '`).
- `current: char` tracks whose turn it is (`'X'` starts).
- Tap a cell → mark it, disable button, increment `moves`.
- `isWin()` checks 8 winning lines (3 rows, 3 columns, 2 diagonals).
- On win → show `"X wins"` / `"O wins"` and **lockBoard(false)**.
- On draw (`moves == 9`) → show `"Draw"` and lock the board.
- **Reset** clears the board, re-enables cells, sets status to `"X to move"`.

Example excerpt:

```java
if (isWin()) {
    status.setText(current + " wins");
    lockBoard(false);
} else if (moves == 9) {
    status.setText("Draw");
    lockBoard(false);
} else {
    current = current == 'X' ? 'O' : 'X';
    status.setText(current + " to move");
}
```

---

## Layout Overview

- `activity_main.xml` defines:
  - A top **TextView** (`@id/statusText`) for status messages
  - A vertical **LinearLayout** containing three horizontal rows
  - Each row contains three equal‑weight **Button** cells (`@id/cell_0`..`cell_8`)
  - A bottom **Reset** button (`@id/resetBtn`)

Snippet:

```xml
<TextView
    android:id="@+id/statusText"
    android:text="X to move"
    android:textAlignment="center"
    android:textSize="20sp" />

<Button
    android:id="@+id/cell_0"
    android:layout_width="0dp"
    android:layout_height="match_parent"
    android:layout_weight="1" />
```

---

## Testing

- Example unit and instrumentation test scaffolds included:
  - `app/src/test/java/com/example/tictactoe/ExampleUnitTest.java`
  - `app/src/androidTest/java/com/example/tictactoe/ExampleInstrumentedTest.java`

Run tests from **Android Studio** or via Gradle:
```
./gradlew test
```

---
