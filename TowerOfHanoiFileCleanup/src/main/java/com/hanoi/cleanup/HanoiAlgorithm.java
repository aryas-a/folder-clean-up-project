package com.hanoi.cleanup;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Implements the Tower of Hanoi recursive algorithm for file organization.
 * Files are moved from source → temporary → destination following the classic Hanoi pattern.
 */
public class HanoiAlgorithm {
    
    private final Consumer<String> logConsumer;
    private int moveCount = 0;
    
    /**
     * Constructor for HanoiAlgorithm
     * @param logConsumer A consumer function to handle log messages
     */
    public HanoiAlgorithm(Consumer<String> logConsumer) {
        this.logConsumer = logConsumer;
    }
    
    /**
     * Initiates the Tower of Hanoi file organization process
     * @param files List of files to organize
     * @param sourceDir Source directory
     * @param tempDir Temporary directory
     * @param destDir Destination directory
     * @return Number of moves performed
     */
    public int organizeFiles(List<File> files, File sourceDir, File tempDir, File destDir) {
        moveCount = 0;
        
        if (files == null || files.isEmpty()) {
            log("No files to organize.");
            return 0;
        }
        
        log("═══════════════════════════════════════");
        log("Starting Tower of Hanoi File Organization");
        log("Files to organize: " + files.size());
        log("═══════════════════════════════════════\n");
        
        // Execute the recursive Hanoi algorithm
        moveFiles(files.size(), files, sourceDir, tempDir, destDir);
        
        log("\n═══════════════════════════════════════");
        log("Organization Complete!");
        log("Total moves: " + moveCount);
        log("═══════════════════════════════════════");
        
        return moveCount;
    }
    
    /**
     * Recursive Tower of Hanoi algorithm implementation
     * @param n Number of files to move
     * @param files List of all files
     * @param source Source folder (rod A)
     * @param auxiliary Temporary folder (rod B)
     * @param destination Destination folder (rod C)
     */
    private void moveFiles(int n, List<File> files, File source, File auxiliary, File destination) {
        if (n <= 0) {
            return;
        }
        
        if (n == 1) {
            // Base case: move one file directly from source to destination
            File file = files.get(files.size() - n);
            moveFile(file, source, destination);
            return;
        }
        
        // Step 1: Move n-1 files from source to auxiliary using destination as temporary
        moveFiles(n - 1, files, source, destination, auxiliary);
        
        // Step 2: Move the nth file from source to destination
        File file = files.get(files.size() - n);
        moveFile(file, source, destination);
        
        // Step 3: Move n-1 files from auxiliary to destination using source as temporary
        moveFiles(n - 1, files, auxiliary, source, destination);
    }
    
    /**
     * Moves a single file from source to destination directory
     * @param file The file to move
     * @param fromDir Source directory
     * @param toDir Destination directory
     */
    private void moveFile(File file, File fromDir, File toDir) {
        try {
            moveCount++;
            
            // Ensure destination directory exists
            if (!toDir.exists()) {
                toDir.mkdirs();
            }
            
            // Create the destination path
            Path destPath = toDir.toPath().resolve(file.getName());
            
            // Handle duplicate file names
            if (Files.exists(destPath)) {
                destPath = generateUniqueFileName(toDir.toPath(), file.getName());
            }
            
            // Move the file
            Files.move(file.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
            
            // Log the move
            String fromFolder = fromDir.getName().isEmpty() ? "Source" : fromDir.getName();
            String toFolder = toDir.getName().isEmpty() ? "Destination" : toDir.getName();
            
            log(String.format("Move #%d: '%s' from [%s] → [%s]", 
                moveCount, file.getName(), fromFolder, toFolder));
            
        } catch (IOException e) {
            log("ERROR: Failed to move " + file.getName() + " - " + e.getMessage());
        }
    }
    
    /**
     * Generates a unique file name if a file with the same name already exists
     * @param directory Target directory
     * @param fileName Original file name
     * @return A unique Path for the file
     */
    private Path generateUniqueFileName(Path directory, String fileName) {
        String nameWithoutExt = fileName;
        String extension = "";
        
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0) {
            nameWithoutExt = fileName.substring(0, lastDot);
            extension = fileName.substring(lastDot);
        }
        
        int counter = 1;
        Path newPath;
        
        do {
            String newFileName = nameWithoutExt + "_" + counter + extension;
            newPath = directory.resolve(newFileName);
            counter++;
        } while (Files.exists(newPath));
        
        return newPath;
    }
    
    /**
     * Logs a message using the provided consumer
     * @param message Message to log
     */
    private void log(String message) {
        if (logConsumer != null) {
            logConsumer.accept(message);
        }
    }
    
    /**
     * Gets the current move count
     * @return Number of moves performed
     */
    public int getMoveCount() {
        return moveCount;
    }
}
