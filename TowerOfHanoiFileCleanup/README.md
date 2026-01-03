# 🗼 Tower of Hanoi File Cleanup

A JavaFX application that uses the **Tower of Hanoi recursive algorithm** to organize messy files into a clean, categorized structure.

![Java](https://img.shields.io/badge/Java-17+-orange?style=flat-square&logo=java)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.1-blue?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-3.8+-red?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

## 📋 Overview

This application demonstrates the classic **Tower of Hanoi** algorithm applied to real-world file organization. Files are intelligently moved from a messy source folder through temporary storage to a well-organized destination, following the recursive Hanoi pattern.

### ✨ Key Features

- **🧠 Tower of Hanoi Algorithm**: Uses recursive logic to organize files step-by-step
- **📁 Smart File Classification**: Automatically categorizes files by type (Images, Documents, Videos, Audio, Code, Archives, Others)
- **🎨 Modern JavaFX UI**: Beautiful gradient interface with glassmorphism effects
- **📊 Visual Tower Representation**: See the three rods (Source, Temporary, Destination) in action
- **📝 Real-time Logging**: Monitor each file move with timestamp and details
- **⏱️ Performance Tracking**: Built-in timer and move counter
- **💾 Export Functionality**: Save the complete cleanup log to a text file
- **🎯 Safe File Handling**: Prevents overwrites with automatic file renaming

## 🖼️ Screenshots

### Main Interface
The application features a vibrant gradient background with three visual rods representing the Tower of Hanoi concept.

### Log Panel
A terminal-style log panel displays all file operations in real-time with timestamps.

## 🏗️ Project Structure

```
TowerOfHanoiFileCleanup/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── hanoi/
│       │           └── cleanup/
│       │               ├── Main.java              # Application entry point
│       │               ├── UIController.java      # JavaFX UI controller
│       │               ├── HanoiAlgorithm.java    # Recursive algorithm
│       │               └── FileManager.java       # File operations
│       └── resources/
│           └── style.css                          # Premium CSS styling
└── pom.xml                                        # Maven configuration
```

## 🚀 Getting Started

### Prerequisites

- **Java 17** or higher
- **Maven 3.8+** (for building)
- **JavaFX 21** (included via Maven dependencies)

### Installation

1. **Clone or extract the project**
   ```bash
   cd TowerOfHanoiFileCleanup
   ```

2. **Build the project with Maven**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn javafx:run
   ```

   Or run directly from your IDE by executing the `Main` class.

### Alternative: Run with JAR

Build an executable JAR:
```bash
mvn clean package
java -jar target/TowerOfHanoiFileCleanup-1.0.0.jar
```

## 📖 How to Use

1. **Launch the application**
2. **Click "Browse..."** to select a messy folder containing files to organize
3. **Review the file count** displayed in the statistics section
4. **Click "🚀 Start Cleanup"** to begin the organization process
5. **Watch the magic happen**:
   - Files are classified by type
   - The Tower of Hanoi algorithm recursively moves files
   - Each move is logged with timestamps
   - Timer tracks the cleanup duration
6. **View results**:
   - Organized files are saved in a new folder: `[OriginalFolder]_Organized`
   - Each file type gets its own subfolder (Images, Documents, Videos, etc.)
7. **Export the log** (optional) by clicking "💾 Export Log"

## 🧩 How the Algorithm Works

The Tower of Hanoi algorithm follows these recursive steps:

1. **Move n-1 files** from Source to Temporary (using Destination as auxiliary)
2. **Move the nth file** from Source to Destination
3. **Move n-1 files** from Temporary to Destination (using Source as auxiliary)

This creates an efficient, predictable pattern for organizing files while demonstrating one of computer science's most elegant recursive algorithms.

### File Classification

Files are automatically categorized by extension:

| Category   | Extensions                                        |
|------------|---------------------------------------------------|
| **Images**     | jpg, jpeg, png, gif, bmp, svg, webp, ico          |
| **Documents**  | pdf, doc, docx, txt, rtf, odt, xls, xlsx, ppt, pptx, csv |
| **Videos**     | mp4, avi, mkv, mov, wmv, flv, webm                |
| **Audio**      | mp3, wav, flac, aac, ogg, wma, m4a                |
| **Archives**   | zip, rar, 7z, tar, gz, bz2                        |
| **Code**       | java, py, js, cpp, c, cs, html, css, xml, json, sql, php |
| **Others**     | All other file types                              |

## 🎨 UI Features

- **Vibrant Gradient Background**: Eye-catching purple-to-pink gradient
- **Glassmorphism Design**: Frosted glass effect on panels
- **Smooth Animations**: Hover effects on buttons and controls
- **Responsive Layout**: Adjusts to window resizing
- **Terminal-Style Log**: Green text on dark background for a hacker aesthetic
- **Visual Tower Rods**: Colored representations of the three Hanoi towers

## ⚙️ Technical Details

### Technologies Used

- **Java 17**: Modern Java with latest features
- **JavaFX 21**: Rich client application platform
- **Maven**: Dependency management and build automation
- **CSS3**: Custom styling with gradients and effects

### Key Classes

- **`Main.java`**: JavaFX application entry point and stage configuration
- **`UIController.java`**: Manages UI components, user interactions, and threading
- **`HanoiAlgorithm.java`**: Implements the recursive Tower of Hanoi algorithm
- **`FileManager.java`**: Handles file I/O, classification, and statistics

## 🔧 Configuration

The application can be customized by modifying constants in the source code:

- **Window dimensions**: `Main.java` (WINDOW_WIDTH, WINDOW_HEIGHT)
- **File categories**: `FileManager.java` (EXTENSION_MAP)
- **UI colors and styling**: `style.css`

## 🐛 Troubleshooting

### Common Issues

1. **"JavaFX runtime components are missing"**
   - Ensure JavaFX is properly configured in your IDE or use Maven to run: `mvn javafx:run`

2. **Files not moving**
   - Check folder permissions
   - Ensure the source folder is not empty
   - Verify no files are locked by other applications

3. **UI not loading correctly**
   - Verify `style.css` is in `src/main/resources/`
   - Check console for CSS loading errors

## 📝 License

This project is released under the MIT License. Feel free to use, modify, and distribute as needed.

## 🤝 Contributing

Contributions are welcome! Some ideas for enhancements:

- Add undo/redo functionality
- Support for recursive folder scanning
- Configurable file type categories
- Drag-and-drop folder selection
- Animation of files moving between rods
- Dark/light theme toggle

## 👨‍💻 Author

**Tower of Hanoi File Cleanup Team**
- Version: 1.0.0
- Created: January 2026

## 🙏 Acknowledgments

- Inspired by the classic Tower of Hanoi puzzle
- Built with modern JavaFX best practices
- Designed with user experience in mind

---

**Enjoy organizing your files the algorithmic way! 🎉**
