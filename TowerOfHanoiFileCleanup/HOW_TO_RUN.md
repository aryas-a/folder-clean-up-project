# 🚀 How to Run This Project

## Option 1: Using an IDE (Recommended)

### IntelliJ IDEA
1. Open IntelliJ IDEA
2. Click **File → Open** and select the `TowerOfHanoiFileCleanup` folder
3. Wait for Maven to download dependencies (may take a few minutes)
4. Find `Main.java` in the project explorer
5. Right-click on `Main.java` and select **Run 'Main.main()'**

### Eclipse
1. Open Eclipse
2. Click **File → Import → Maven → Existing Maven Projects**
3. Browse to the `TowerOfHanoiFileCleanup` folder and click Finish
4. Wait for Maven to download dependencies
5. Right-click on the project → **Run As → Java Application**
6. Select `Main` class and click OK

### VS Code
1. Install the **Extension Pack for Java** and **JavaFX Support** extensions
2. Open the `TowerOfHanoiFileCleanup` folder in VS Code
3. Wait for the Java extension to load the project
4. Open `Main.java`
5. Click the **Run** button that appears above the `main` method

## Option 2: Using Command Line (if Maven is installed)

If you have Maven installed on your system:

```bash
cd TowerOfHanoiFileCleanup
mvn clean javafx:run
```

## Option 3: Manual Compilation (Advanced)

If Maven is not available, you can manually download JavaFX and compile:

1. **Download JavaFX SDK** from https://openjfx.io/
2. **Extract** it to a location (e.g., `C:\javafx-sdk-21`)
3. **Compile** the project:
   ```bash
   javac --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml -d bin src\main\java\com\hanoi\cleanup\*.java
   ```
4. **Run** the application:
   ```bash
   java --module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls,javafx.fxml -cp "bin;src\main\resources" com.hanoi.cleanup.Main
   ```

## ✅ What You Need

- **Java 17 or higher** - [Download here](https://adoptium.net/)
- **Maven** (optional) - [Download here](https://maven.apache.org/download.cgi)
- **An IDE** (IntelliJ IDEA, Eclipse, or VS Code recommended)

## 🎯 First Time Setup

The first time you run the project, Maven will download JavaFX dependencies. This only happens once and may take 2-5 minutes depending on your internet connection.

## ❓ Troubleshooting

### "Error: JavaFX runtime components are missing"
- Make sure you're using Java 17 or higher
- If using command line, include the `--module-path` and `--add-modules` flags
- In your IDE, make sure JavaFX is properly configured in the project settings

### "Maven not found"
- Use an IDE instead (IntelliJ IDEA Community Edition is free and works great)
- Or download Maven from https://maven.apache.org/

### "Cannot find Main class"
- Make sure the full package path is correct: `com.hanoi.cleanup.Main`
- Rebuild the project in your IDE

---

**Recommended: Use IntelliJ IDEA Community Edition for the easiest experience!**
