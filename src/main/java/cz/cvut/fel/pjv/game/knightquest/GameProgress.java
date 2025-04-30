package cz.cvut.fel.pjv.game.knightquest;

import java.io.*;
import java.util.logging.Logger;

/**
 * Handles saving and loading of game progress.
 * Tracks which levels have been completed by the player.
 */
public class GameProgress {
    private static final String SAVE_FILE = "game_progress.txt";
    private static final Logger logger = Logger.getLogger("GameProgress");
    
    private boolean level1Completed;

    public GameProgress() {
        level1Completed = false;
    }

    public boolean isLevel1Completed() {
        return level1Completed;
    }

    public void setLevel1Completed() {
        this.level1Completed = true;
        saveProgress();
    }

    /**
     * Saves the current game progress to a file.
     */
    private void saveProgress() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_FILE))) {
            writer.write("Level 1: " + (level1Completed ? "COMPLETED" : "NOT COMPLETED"));
            logger.info("Game progress saved successfully");
        } catch (IOException e) {
            logger.severe("Failed to save game progress: " + e.getMessage());
        }
    }

    /**
     * Loads game progress from file. If no save file exists, returns a new GameProgress instance.
     * @return GameProgress object with loaded or default values
     */
    public static GameProgress loadProgress() {
        GameProgress progress = new GameProgress();
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            String line = reader.readLine();
            if (line != null && line.contains("COMPLETED")) {
                progress.level1Completed = true;
            }
            logger.info("Game progress loaded successfully");
        } catch (IOException e) {
            logger.info("No save file found, starting with new progress");
        }
        return progress;
    }
}