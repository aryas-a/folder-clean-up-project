package com.hanoi.cleanup;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.util.Duration;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * JavaFX Controller for the Tower of Hanoi File Cleanup UI
 */
public class UIController {
    
    private final FileManager fileManager;
    private final HanoiAlgorithm hanoiAlgorithm;
    
    // UI Components
    private VBox rootLayout;
    private TextField folderPathField;
    private TextArea logArea;
    private Label statusLabel;
    private Label timerLabel;
    private Label moveCountLabel;
    private Label fileCountLabel;
    private Button browseButton;
    private Button startButton;
    private Button exportButton;
    private ProgressBar progressBar;
    
    // Visual Tower Components
    private VBox sourceRod;
    private VBox tempRod;
    private VBox destRod;
    
    // State
    private File selectedFolder;
    private long startTime;
    private Timeline timer;
    private final AtomicInteger elapsedSeconds = new AtomicInteger(0);
    private final StringBuilder logContent = new StringBuilder();
    
    /**
     * Constructor
     */
    public UIController() {
        this.fileManager = new FileManager();
        this.hanoiAlgorithm = new HanoiAlgorithm(this::appendLog);
    }
    
    /**
     * Creates and returns the main UI layout
     * @return Root ScrollPane layout
     */
    public Parent createUI() {
        rootLayout = new VBox(20);
        rootLayout.getStyleClass().add("root-container");
        rootLayout.setPadding(new Insets(30));
        
        // Title
        Label titleLabel = new Label("🗼 Tower of Hanoi File Cleanup");
        titleLabel.getStyleClass().add("title");
        
        Label subtitleLabel = new Label("Organize your messy files using the ancient Tower of Hanoi algorithm");
        subtitleLabel.getStyleClass().add("subtitle");
        
        // Folder Selection Section
        VBox folderSection = createFolderSelectionSection();
        
        // Statistics Section
        HBox statsSection = createStatsSection();
        
        // Visual Tower Representation
        HBox towerSection = createTowerSection();
        
        // Log Section
        VBox logSection = createLogSection();
        
        // Control Buttons
        HBox controlSection = createControlSection();
        
        // Add all sections to root
        rootLayout.getChildren().addAll(
            titleLabel,
            subtitleLabel,
            folderSection,
            statsSection,
            towerSection,
            logSection,
            controlSection
        );
        
        // Wrap in ScrollPane to ensure all content is visible
        ScrollPane scrollPane = new ScrollPane(rootLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStyleClass().add("root-scroll");
        
        return scrollPane;
    }
    
    /**
     * Creates folder selection section
     */
    private VBox createFolderSelectionSection() {
        VBox section = new VBox(10);
        section.getStyleClass().add("section");
        
        Label label = new Label("📁 Select Messy Folder:");
        label.getStyleClass().add("section-label");
        
        HBox inputBox = new HBox(10);
        inputBox.setAlignment(Pos.CENTER_LEFT);
        
        folderPathField = new TextField();
        folderPathField.setPromptText("No folder selected...");
        folderPathField.setEditable(false);
        folderPathField.getStyleClass().add("path-field");
        HBox.setHgrow(folderPathField, Priority.ALWAYS);
        
        browseButton = new Button("Browse...");
        browseButton.getStyleClass().add("button");
        browseButton.setOnAction(e -> selectFolder());
        
        inputBox.getChildren().addAll(folderPathField, browseButton);
        section.getChildren().addAll(label, inputBox);
        
        return section;
    }
    
    /**
     * Creates statistics section
     */
    private HBox createStatsSection() {
        HBox section = new HBox(20);
        section.getStyleClass().add("stats-section");
        section.setAlignment(Pos.CENTER);
        
        fileCountLabel = createStatLabel("📊 Files: 0");
        moveCountLabel = createStatLabel("🔄 Moves: 0");
        timerLabel = createStatLabel("⏱️ Time: 00:00");
        
        section.getChildren().addAll(fileCountLabel, moveCountLabel, timerLabel);
        
        return section;
    }
    
    /**
     * Creates a stat label
     */
    private Label createStatLabel(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("stat-label");
        return label;
    }
    
    /**
     * Creates visual tower representation section
     */
    private HBox createTowerSection() {
        HBox section = new HBox(30);
        section.getStyleClass().add("tower-section");
        section.setAlignment(Pos.CENTER);
        section.setPrefHeight(200);
        
        sourceRod = createRod("Source", "#FF6B6B");
        tempRod = createRod("Temporary", "#4ECDC4");
        destRod = createRod("Destination", "#95E1D3");
        
        section.getChildren().addAll(sourceRod, tempRod, destRod);
        
        return section;
    }
    
    /**
     * Creates a visual rod representation
     */
    private VBox createRod(String name, String color) {
        VBox rod = new VBox(5);
        rod.getStyleClass().add("rod");
        rod.setAlignment(Pos.BOTTOM_CENTER);
        rod.setPrefWidth(150);
        rod.setMinHeight(180);
        
        Label label = new Label(name);
        label.getStyleClass().add("rod-label");
        label.setStyle("-fx-text-fill: " + color + ";");
        
        // Rod base
        StackPane base = new StackPane();
        base.getStyleClass().add("rod-base");
        base.setPrefHeight(10);
        base.setPrefWidth(120);
        base.setStyle("-fx-background-color: " + color + ";");
        
        // Rod pole
        StackPane pole = new StackPane();
        pole.getStyleClass().add("rod-pole");
        pole.setPrefWidth(8);
        pole.setMinHeight(150);
        pole.setStyle("-fx-background-color: " + color + ";");
        
        VBox.setVgrow(pole, Priority.ALWAYS);
        
        rod.getChildren().addAll(label, pole, base);
        
        return rod;
    }
    
    /**
     * Creates log section
     */
    private VBox createLogSection() {
        VBox section = new VBox(10);
        section.getStyleClass().add("section");
        
        Label label = new Label("📝 Activity Log:");
        label.getStyleClass().add("section-label");
        
        logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setWrapText(true);
        logArea.getStyleClass().add("log-area");
        logArea.setPrefRowCount(8);
        logArea.setMaxHeight(200);
        VBox.setVgrow(logArea, Priority.ALWAYS);
        
        progressBar = new ProgressBar(0);
        progressBar.getStyleClass().add("progress-bar");
        progressBar.setPrefWidth(Double.MAX_VALUE);
        progressBar.setVisible(false);
        
        statusLabel = new Label("Ready to organize files");
        statusLabel.getStyleClass().add("status-label");
        
        section.getChildren().addAll(label, logArea, progressBar, statusLabel);
        
        return section;
    }
    
    /**
     * Creates control button section
     */
    private HBox createControlSection() {
        HBox section = new HBox(15);
        section.setAlignment(Pos.CENTER);
        section.getStyleClass().add("control-section");
        
        startButton = new Button("🚀 Start Cleanup");
        startButton.getStyleClass().addAll("button", "primary-button");
        startButton.setOnAction(e -> startCleanup());
        startButton.setDisable(true);
        
        exportButton = new Button("💾 Export Log");
        exportButton.getStyleClass().add("button");
        exportButton.setOnAction(e -> exportLog());
        exportButton.setDisable(true);
        
        Button clearButton = new Button("🗑️ Clear Log");
        clearButton.getStyleClass().add("button");
        clearButton.setOnAction(e -> clearLog());
        
        section.getChildren().addAll(startButton, exportButton, clearButton);
        
        return section;
    }
    
    /**
     * Handles folder selection
     */
    private void selectFolder() {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Select Messy Folder to Organize");
        
        File folder = chooser.showDialog(rootLayout.getScene().getWindow());
        
        if (folder != null && folder.exists() && folder.isDirectory()) {
            selectedFolder = folder;
            folderPathField.setText(folder.getAbsolutePath());
            
            // Scan folder and update UI
            List<File> files = fileManager.scanDirectory(folder);
            fileCountLabel.setText("📊 Files: " + files.size());
            
            startButton.setDisable(files.isEmpty());
            
            appendLog("Selected folder: " + folder.getAbsolutePath());
            appendLog("Found " + files.size() + " files to organize.\n");
        }
    }
    
    /**
     * Starts the cleanup process
     */
    private void startCleanup() {
        if (selectedFolder == null) {
            showAlert("No Folder Selected", "Please select a folder first.");
            return;
        }
        
        // Disable controls
        browseButton.setDisable(true);
        startButton.setDisable(true);
        progressBar.setVisible(true);
        progressBar.setProgress(-1); // Indeterminate
        
        statusLabel.setText("Organizing files...");
        
        // Start timer
        startTimer();
        
        // Run in background thread
        new Thread(() -> {
            try {
                // Scan files
                List<File> files = fileManager.scanDirectory(selectedFolder);
                
                if (files.isEmpty()) {
                    Platform.runLater(() -> {
                        statusLabel.setText("No files to organize");
                        resetUI();
                    });
                    return;
                }
                
                // Classify files
                Map<String, List<File>> classified = fileManager.classifyFiles(files);
                
                Platform.runLater(() -> {
                    appendLog("\nFile Classification:");
                    classified.forEach((category, categoryFiles) -> {
                        appendLog("  " + category + ": " + categoryFiles.size() + " files");
                    });
                    appendLog("");
                });
                
                // Create organized folders
                File organizedBase = new File(selectedFolder.getParent(), selectedFolder.getName() + "_Organized");
                File tempFolder = new File(organizedBase, "_Temp");
                
                tempFolder.mkdirs();
                
                // Process each category
                for (Map.Entry<String, List<File>> entry : classified.entrySet()) {
                    String category = entry.getKey();
                    List<File> categoryFiles = entry.getValue();
                    
                    File destFolder = new File(organizedBase, category);
                    destFolder.mkdirs();
                    
                    Platform.runLater(() -> 
                        appendLog("\n▶ Processing category: " + category + "\n")
                    );
                    
                    // Apply Hanoi algorithm
                    hanoiAlgorithm.organizeFiles(categoryFiles, selectedFolder, tempFolder, destFolder);
                }
                
                // Update final stats
                int totalMoves = hanoiAlgorithm.getMoveCount();
                
                Platform.runLater(() -> {
                    stopTimer();
                    moveCountLabel.setText("🔄 Moves: " + totalMoves);
                    statusLabel.setText("✅ Cleanup completed successfully!");
                    progressBar.setProgress(1.0);
                    exportButton.setDisable(false);
                    
                    appendLog("\n✨ All files organized successfully!");
                    appendLog("Output directory: " + organizedBase.getAbsolutePath());
                });
                
            } catch (Exception e) {
                Platform.runLater(() -> {
                    stopTimer();
                    statusLabel.setText("❌ Error during cleanup");
                    appendLog("\nERROR: " + e.getMessage());
                    resetUI();
                });
            }
        }).start();
    }
    
    /**
     * Starts the timer
     */
    private void startTimer() {
        startTime = System.currentTimeMillis();
        elapsedSeconds.set(0);
        
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            int seconds = elapsedSeconds.incrementAndGet();
            int mins = seconds / 60;
            int secs = seconds % 60;
            timerLabel.setText(String.format("⏱️ Time: %02d:%02d", mins, secs));
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
    }
    
    /**
     * Stops the timer
     */
    private void stopTimer() {
        if (timer != null) {
            timer.stop();
        }
    }
    
    /**
     * Resets UI to initial state
     */
    private void resetUI() {
        browseButton.setDisable(false);
        startButton.setDisable(selectedFolder == null);
        progressBar.setVisible(false);
        progressBar.setProgress(0);
    }
    
    /**
     * Appends message to log
     */
    private void appendLog(String message) {
        Platform.runLater(() -> {
            String timestamp = new SimpleDateFormat("HH:mm:ss").format(new Date());
            String logLine = "[" + timestamp + "] " + message + "\n";
            logArea.appendText(logLine);
            logContent.append(logLine);
        });
    }
    
    /**
     * Clears the log
     */
    private void clearLog() {
        logArea.clear();
        logContent.setLength(0);
        moveCountLabel.setText("🔄 Moves: 0");
        timerLabel.setText("⏱️ Time: 00:00");
        statusLabel.setText("Ready to organize files");
    }
    
    /**
     * Exports log to file
     */
    private void exportLog() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Export Cleanup Log");
        chooser.setInitialFileName("hanoi_cleanup_log.txt");
        chooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );
        
        File file = chooser.showSaveDialog(rootLayout.getScene().getWindow());
        
        if (file != null) {
            boolean success = fileManager.exportLog(logContent.toString(), file);
            if (success) {
                showAlert("Export Successful", "Log exported to:\n" + file.getAbsolutePath());
            } else {
                showAlert("Export Failed", "Failed to export log file.");
            }
        }
    }
    
    /**
     * Shows an alert dialog
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
