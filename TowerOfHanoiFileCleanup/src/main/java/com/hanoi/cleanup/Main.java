package com.hanoi.cleanup;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.InputStream;

/**
 * Main entry point for the Tower of Hanoi File Cleanup application
 * 
 * This application demonstrates the Tower of Hanoi recursive algorithm
 * applied to real-world file organization. Files are moved from a messy
 * source folder through temporary storage to a well-organized destination.
 * 
 * @author Tower of Hanoi File Cleanup Team
 * @version 1.0.0
 */
public class Main extends Application {
    
    private static final String APP_TITLE = "Tower of Hanoi File Cleanup";
    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 800;
    private static final int MIN_WIDTH = 800;
    private static final int MIN_HEIGHT = 600;
    
    @Override
    public void start(Stage primaryStage) {
        try {
            // Create UI controller
            UIController uiController = new UIController();
            Parent root = uiController.createUI();
            
            // Create scene with CSS styling
            Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
            
            // Load CSS stylesheet
            String css = getClass().getResource("/style.css").toExternalForm();
            scene.getStylesheets().add(css);
            
            // Configure stage
            primaryStage.setTitle(APP_TITLE);
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(MIN_WIDTH);
            primaryStage.setMinHeight(MIN_HEIGHT);
            
            // Set application icon (optional - will use default if not found)
            try {
                InputStream iconStream = getClass().getResourceAsStream("/icon.png");
                if (iconStream != null) {
                    primaryStage.getIcons().add(new Image(iconStream));
                }
            } catch (Exception e) {
                // Icon loading is optional, continue without it
                System.out.println("Note: Application icon not found, using default.");
            }
            
            // Show the application
            primaryStage.show();
            
            System.out.println("═══════════════════════════════════════════════");
            System.out.println("Tower of Hanoi File Cleanup - Application Started");
            System.out.println("Version: 1.0.0");
            System.out.println("═══════════════════════════════════════════════");
            
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @Override
    public void stop() {
        System.out.println("\n═══════════════════════════════════════════════");
        System.out.println("Tower of Hanoi File Cleanup - Application Stopped");
        System.out.println("═══════════════════════════════════════════════");
    }
    
    /**
     * Main method - entry point for the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Launch JavaFX application
        launch(args);
    }
}
