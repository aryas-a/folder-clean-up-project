package com.hanoi.cleanup;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Handles file scanning, classification, and directory management
 */
public class FileManager {
    
    // File type categories
    public static final String CATEGORY_IMAGES = "Images";
    public static final String CATEGORY_DOCUMENTS = "Documents";
    public static final String CATEGORY_VIDEOS = "Videos";
    public static final String CATEGORY_AUDIO = "Audio";
    public static final String CATEGORY_ARCHIVES = "Archives";
    public static final String CATEGORY_CODE = "Code";
    public static final String CATEGORY_OTHERS = "Others";
    
    // File extension mappings
    private static final Map<String, String> EXTENSION_MAP = new HashMap<>();
    
    static {
        // Images
        EXTENSION_MAP.put("jpg", CATEGORY_IMAGES);
        EXTENSION_MAP.put("jpeg", CATEGORY_IMAGES);
        EXTENSION_MAP.put("png", CATEGORY_IMAGES);
        EXTENSION_MAP.put("gif", CATEGORY_IMAGES);
        EXTENSION_MAP.put("bmp", CATEGORY_IMAGES);
        EXTENSION_MAP.put("svg", CATEGORY_IMAGES);
        EXTENSION_MAP.put("webp", CATEGORY_IMAGES);
        EXTENSION_MAP.put("ico", CATEGORY_IMAGES);
        
        // Documents
        EXTENSION_MAP.put("pdf", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("doc", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("docx", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("txt", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("rtf", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("odt", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("xls", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("xlsx", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("ppt", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("pptx", CATEGORY_DOCUMENTS);
        EXTENSION_MAP.put("csv", CATEGORY_DOCUMENTS);
        
        // Videos
        EXTENSION_MAP.put("mp4", CATEGORY_VIDEOS);
        EXTENSION_MAP.put("avi", CATEGORY_VIDEOS);
        EXTENSION_MAP.put("mkv", CATEGORY_VIDEOS);
        EXTENSION_MAP.put("mov", CATEGORY_VIDEOS);
        EXTENSION_MAP.put("wmv", CATEGORY_VIDEOS);
        EXTENSION_MAP.put("flv", CATEGORY_VIDEOS);
        EXTENSION_MAP.put("webm", CATEGORY_VIDEOS);
        
        // Audio
        EXTENSION_MAP.put("mp3", CATEGORY_AUDIO);
        EXTENSION_MAP.put("wav", CATEGORY_AUDIO);
        EXTENSION_MAP.put("flac", CATEGORY_AUDIO);
        EXTENSION_MAP.put("aac", CATEGORY_AUDIO);
        EXTENSION_MAP.put("ogg", CATEGORY_AUDIO);
        EXTENSION_MAP.put("wma", CATEGORY_AUDIO);
        EXTENSION_MAP.put("m4a", CATEGORY_AUDIO);
        
        // Archives
        EXTENSION_MAP.put("zip", CATEGORY_ARCHIVES);
        EXTENSION_MAP.put("rar", CATEGORY_ARCHIVES);
        EXTENSION_MAP.put("7z", CATEGORY_ARCHIVES);
        EXTENSION_MAP.put("tar", CATEGORY_ARCHIVES);
        EXTENSION_MAP.put("gz", CATEGORY_ARCHIVES);
        EXTENSION_MAP.put("bz2", CATEGORY_ARCHIVES);
        
        // Code
        EXTENSION_MAP.put("java", CATEGORY_CODE);
        EXTENSION_MAP.put("py", CATEGORY_CODE);
        EXTENSION_MAP.put("js", CATEGORY_CODE);
        EXTENSION_MAP.put("cpp", CATEGORY_CODE);
        EXTENSION_MAP.put("c", CATEGORY_CODE);
        EXTENSION_MAP.put("cs", CATEGORY_CODE);
        EXTENSION_MAP.put("html", CATEGORY_CODE);
        EXTENSION_MAP.put("css", CATEGORY_CODE);
        EXTENSION_MAP.put("xml", CATEGORY_CODE);
        EXTENSION_MAP.put("json", CATEGORY_CODE);
        EXTENSION_MAP.put("sql", CATEGORY_CODE);
        EXTENSION_MAP.put("php", CATEGORY_CODE);
    }
    
    /**
     * Scans a directory and returns all files (non-recursively)
     * @param directory Directory to scan
     * @return List of files found
     */
    public List<File> scanDirectory(File directory) {
        List<File> files = new ArrayList<>();
        
        if (directory == null || !directory.exists() || !directory.isDirectory()) {
            return files;
        }
        
        File[] fileArray = directory.listFiles();
        if (fileArray != null) {
            for (File file : fileArray) {
                if (file.isFile()) {
                    files.add(file);
                }
            }
        }
        
        return files;
    }
    
    /**
     * Classifies files by their type/extension
     * @param files List of files to classify
     * @return Map of category to list of files
     */
    public Map<String, List<File>> classifyFiles(List<File> files) {
        Map<String, List<File>> classified = new HashMap<>();
        
        for (File file : files) {
            String category = getFileCategory(file);
            classified.computeIfAbsent(category, k -> new ArrayList<>()).add(file);
        }
        
        return classified;
    }
    
    /**
     * Determines the category of a file based on its extension
     * @param file File to categorize
     * @return Category name
     */
    public String getFileCategory(File file) {
        String fileName = file.getName();
        int lastDot = fileName.lastIndexOf('.');
        
        if (lastDot > 0 && lastDot < fileName.length() - 1) {
            String extension = fileName.substring(lastDot + 1).toLowerCase();
            return EXTENSION_MAP.getOrDefault(extension, CATEGORY_OTHERS);
        }
        
        return CATEGORY_OTHERS;
    }
    
    /**
     * Creates the destination folder structure for organized files
     * @param baseDir Base directory for organized files
     * @param categories List of categories to create folders for
     * @return Map of category to directory
     */
    public Map<String, File> createCategoryFolders(File baseDir, Set<String> categories) {
        Map<String, File> folders = new HashMap<>();
        
        for (String category : categories) {
            File categoryDir = new File(baseDir, category);
            if (!categoryDir.exists()) {
                categoryDir.mkdirs();
            }
            folders.put(category, categoryDir);
        }
        
        return folders;
    }
    
    /**
     * Exports the cleanup log to a text file
     * @param logContent Content to write to the log file
     * @param outputFile File to write the log to
     * @return true if successful, false otherwise
     */
    public boolean exportLog(String logContent, File outputFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            writer.println("═══════════════════════════════════════════════");
            writer.println("Tower of Hanoi File Cleanup Log");
            writer.println("Date: " + new Date());
            writer.println("═══════════════════════════════════════════════\n");
            writer.println(logContent);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Gets statistics about the files
     * @param files List of files
     * @return Map of statistics
     */
    public Map<String, Object> getFileStatistics(List<File> files) {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalFiles", files.size());
        
        Map<String, List<File>> classified = classifyFiles(files);
        stats.put("categories", classified.keySet().size());
        stats.put("classification", classified.entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey, 
                e -> e.getValue().size()
            )));
        
        long totalSize = files.stream()
            .mapToLong(File::length)
            .sum();
        stats.put("totalSize", totalSize);
        stats.put("totalSizeMB", totalSize / (1024.0 * 1024.0));
        
        return stats;
    }
}
