# 🎓 Tower of Hanoi File Cleanup - Group Presentation Guide

Here is a complete plan to ace your presentation! This guide divides the project into **4 distinct roles**, so everyone has something important to say.

---

## 👥 Team Roles (4 People)

### 👤 aryas: The Project Lead (Introduction & Main Setup)
**Focus:** What is this app? Why did we build it? How does it start?
**Files:** `Main.java`, `pom.xml`

**Talking Points:**
1.  **The Problem:** "We all have messy download folders. We wanted a fun, algorithmic way to clean them up."
2.  **The Solution:** "We built a JavaFX desktop app that organizes files by type (Images, Videos, etc.)."
3.  **The Twist:** "Instead of just moving files instantly, we used the **Tower of Hanoi** recursive algorithm to move them step-by-step, visualizing the computer science concept."
4.  **Tech Stack:** "We used Java 17, JavaFX for the UI, and Maven for dependency management."
5.  **Demo:** Run the app and show the "Browse" feature.

### 👤 Person 2: The Algorithm Expert (The Core Logic)
**Focus:** How does the Tower of Hanoi work? What is Recursion?
**Files:** `HanoiAlgorithm.java`

**Talking Points:**
1.  **The Concept:** "The Tower of Hanoi is a classic puzzle. You have 3 rods: Source, Temporary, and Destination."
2.  **The Recursion:** "We implemented a recursive function `moveFiles(n, source, temp, dest)`."
    *   *Step 1:* Move `n-1` files from **Source** → **Temp**.
    *   *Step 2:* Move the largest file (the nth file) from **Source** → **Destination**.
    *   *Step 3:* Move the `n-1` files from **Temp** → **Destination**.
3.  **Code Highlight:** Show the `moveFiles` method. Explain that `n` is the number of files.
4.  **Why Recursion?** "It breaks a huge problem (moving 100 files) into smaller, identical sub-problems."

### 👤 Person 3: The File Manager (Data Handling)
**Focus:** How do we handle real files? How do we sort them?
**Files:** `FileManager.java`

**Talking Points:**
1.  **Scanning:** "First, we scan the selected folder to find all files."
2.  **Classification:** "We created a `HashMap` that maps extensions to categories."
    *   `jpg, png` → **Images**
    *   `pdf, docx` → **Documents**
3.  **Safety:** "We ensure we don't overwrite files. If `report.pdf` exists, we rename the new one to `report_1.pdf`."
4.  **The "Disks":** "In our analogy, the files are the 'disks' of the Tower of Hanoi."

### 👤 Person 4: The UI/UX Developer (Interface & Threading)
**Focus:** How does it look? How do we keep it responsive?
**Files:** `UIController.java`, `style.css`

**Talking Points:**
1.  **Modern Design:** "We didn't want a boring gray app. We used CSS to give it a 'Glassmorphism' look with gradients."
2.  **The Challenge:** "If we run the algorithm on the main thread, the app freezes."
3.  **The Solution:** "We run the cleanup in a background `Thread`."
4.  **Updates:** "We use `Platform.runLater()` to safely update the UI (progress bar, logs) from that background thread."
5.  **Live Demo:** Click "Start Cleanup" and show the logs scrolling and the timer running.

---

## 🧠 Key Concepts to Explain

### 1. Recursion (The "Magic")
*   **Analogy:** Imagine moving a stack of books. To move the bottom book, you first have to move all the books above it. That's recursion!
*   **In Code:**
    ```java
    private void moveFiles(int n, ...) {
        if (n == 1) { moveFile(); return; } // Base case
        moveFiles(n-1, ...); // Recursive step
    }
    ```

### 2. JavaFX & CSS
*   Explain that JavaFX allows us to style apps just like websites using CSS (`-fx-background-color`, etc.).

### 3. Threading
*   Explain that long tasks (like moving 100 files) block the screen. A background thread is like hiring a separate worker to do the job while the main worker (UI) keeps listening to mouse clicks.

---

## ❓ Potential Questions from Teacher

**Q: Why use Tower of Hanoi? It's slower than just moving files directly.**
*   **A:** "You're right! It's inefficient for just moving files (O(2^n) complexity). But the goal of this project was to **visualize an algorithm**. We wanted to see recursion in action using real-world data."

**Q: What happens if I select an empty folder?**
*   **A:** "Our `UIController` checks for that. The 'Start' button is disabled until valid files are found."

**Q: How do you handle exceptions?**
*   **A:** "We use `try-catch` blocks in `FileManager`. If a file is locked or permission is denied, we log the error and continue to the next file instead of crashing."
