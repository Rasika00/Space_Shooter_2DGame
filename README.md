# 🚀 Space Shooter 2D



https://github.com/user-attachments/assets/be21e0fa-a37d-4838-9dcf-59bdc1b4840b



An arcade-style 2D space shooter game built with **Java (Swing & AWT)**. Battle waves of incoming asteroids and alien threats across multiple levels, upgrade your survival skills, and aim for the highest score!

---

## 🎮 Gameplay Preview

```
  ▲                 ★             ✦               ▲
 [X]  <-- Enemy            ▲                     [X]  <-- Enemy
                          [X]
                                      ✦
        | |  <-- Lasers
        | |

       /▲\   <-- Player Ship
      /_|_\\
```

---

## ✨ Features

- **🎯 Dual Control Schemes**: Play seamlessly using **Keyboard** or **Mouse** controls.
- **⚡ Multiple Difficulty Modes**:
  - **EASY**: 5 starting lives, moderate enemy spawn rates and movement speed.
  - **HARD**: 3 starting lives, faster enemies, and aggressive spawn frequencies.
- **🌌 Dynamic Level Progression**:
  - 4 progressively challenging levels.
  - Distinct enemy sprites and adaptive space backgrounds per level (`assets/background1.png` - `background4.png`).
  - Score threshold system (250 points to level up) with real-time HUD alerts.
- **💥 Visual & Audio Effects**:
  - Custom sound effects for laser fire, explosions, game over, and looped background menu music.
  - Invincibility frame blinking animation after taking damage.
  - Graceful fallback rendering if any asset fails to load.
- **🖥️ Responsive Scaling & Fullscreen Support**:
  - Proportional aspect-ratio scaling to preserve retro visuals across different screen resolutions.
  - Seamless Fullscreen toggle (`Spacebar` in menu/pause).
- **📦 Ready to Play**: Includes both standalone runnable `.jar` and Windows `.exe` packages.

---

## 🕹️ Controls

### In-Game Controls

| Action | Keyboard Mode | Mouse Mode |
| :--- | :--- | :--- |
| **Move Left / Right** | `←` / `→` (Arrow Keys) | Cursor Position |
| **Move Up / Down** | `↑` / `↓` (Arrow Keys) | Cursor Position |
| **Shoot / Fire** | `Right Ctrl` or `NumPad 0` | `Left Click` |
| **Pause / Resume** | `ESC` | `ESC` |

### Menu & General Controls

| Action | Key / Input |
| :--- | :--- |
| **Navigate Menu** | `↑` / `↓` Arrow Keys or Mouse Hover |
| **Toggle Options (Difficulty / Controls)** | `←` / `→` Arrow Keys or Click on option |
| **Confirm / Start Game** | `Enter` or Click **START GAME** |
| **Toggle Fullscreen** | `Spacebar` *(Menu & Non-Playing States)* |
| **Return to Menu** | `M` *(Game Over screen)* / `Enter` *(Paused screen)* |

---

## 📁 Project Structure

```text
Space_Shooter_2DGame/
│
├── assets/                  # Game multimedia assets
│   ├── background1.png      # Level 1 background
│   ├── background2.png      # Level 2 background
│   ├── background3.png      # Level 3 background
│   ├── bullet.png           # Laser projectile sprite
│   ├── enemy1.png           # Level 1 enemy sprite
│   ├── enemy2.png           # Level 2 enemy sprite
│   ├── enemy3.png           # Level 3 enemy sprite
│   ├── enemy4.png           # Level 4 enemy sprite
│   ├── player.png           # Spaceship sprite
│   ├── title.png            # Main menu banner
│   ├── shoot.wav            # Laser sound effect
│   ├── explosion.wav        # Destruction sound effect
│   ├── gameover.wav         # Game over sound effect
│   └── menu_music.wav       # Main menu background music
│
├── AssetManager.java        # Central asset loading with fallback renderers
├── Game.java                # Main entry point & JFrame initialization
├── GamePanel.java           # Core game loop, input handling, state manager & rendering
├── Rock.java                # Enemy / asteroid entity logic & rendering
├── Shot.java                # Player bullet entity logic & rendering
├── SoundManager.java        # Audio playback, looping, and resource handling
├── Spaceship.java           # Player ship entity & bounding box
│
├── ShootingGame.jar         # Pre-compiled executable JAR file
├── SpaceShooter.exe         # Standalone Windows executable (Launch4j)
└── README.md                # Project documentation
```

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK) 8 or higher** (JDK 17+ or 21 recommended).
- Windows OS (if running the `.exe` directly).

---

### Option 1: Run Pre-built Executable (Windows)
Simply double-click:
```text
SpaceShooter.exe
```

---

### Option 2: Run via Executable JAR
Open your terminal in the project directory and run:
```bash
java -jar ShootingGame.jar
```

---

### Option 3: Compile and Run from Source

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Rasika00/Space_Shooter_2DGame.git
   cd Space_Shooter_2DGame
   ```

2. **Compile all Java source files:**
   ```bash
   javac *.java
   ```

3. **Launch the game:**
   ```bash
   java Game
   ```

---

## 🛠️ Technical Details & Architecture

- **Engine / Library**: Pure Java Swing (`javax.swing.JPanel`, `javax.swing.JFrame`) and Java 2D Graphics (`java.awt.Graphics2D`, `AffineTransform`).
- **Game Loop**: Swing `Timer` running at ~60 FPS (16ms per frame tick) updating positions, collisions, and redrawing.
- **Thread Safety**: Concurrent collections (`CopyOnWriteArrayList`) utilized for safely managing dynamic bullet and asteroid collections during game updates.
- **Resolution Independence**: Scaled virtual resolution (800x600 base space) rendered dynamically into any window size or fullscreen mode while maintaining aspect ratio and centering.

---

## 📜 License
This project is open source and available under the [MIT License](LICENSE) (or standard academic/educational use).
