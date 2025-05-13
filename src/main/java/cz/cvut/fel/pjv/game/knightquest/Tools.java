package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import java.io.IOException;
import java.util.logging.Logger;

/**
 * Utility class providing common game tools, messages, map data, and UI styling methods.
 * Contains static resources and helper methods used across different game components.
 */
public class Tools {
    public static String princessMessage = "Press E to save princess";

    /** Level 1 collision map data. 1 represents walkable area, 0 represents collision */
    protected static final int[][] map1 = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };
    /** Level 2 collision map data. 1 represents walkable area, 0 represents collision */
    protected static final int[][] map2 = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0}
    };

    private static int currentCharIndex = 0;
    private static long lastCharTime = 0;
    private static final Font messageFont = Font.loadFont(Tools.class.getResourceAsStream("/yoster.ttf"), 13);
    /**
     * Draws a message on screen that fades over time.
     * Used for displaying temporary game notifications.
     * @param gc Graphics context to draw on
     * @param now Current time in nanoseconds
     * @param message Message to display
     * @param messageX X-coordinate for a message
     * @param messageY Y-coordinate for a message
     */
    public static void drawAnimatedMessage(GraphicsContext gc, long now, String message, int messageX, int messageY) {
        if (currentCharIndex < message.length()) {
            if (now - lastCharTime > 30_000_000) {
                currentCharIndex++;
                lastCharTime = now;
            }
        }

        gc.setFill(Color.WHITE);
        gc.setFont(messageFont);
        String partial = message.substring(0, currentCharIndex);
        String[] lines = partial.split("\n");
        for (int i = 0; i < lines.length; i++) {
            gc.fillText(lines[i], messageX, messageY + i * 20);
        }
    }

    /**
     * Applies standard button styling for game menus.
     * Sets font, colors, and dimensions for consistent UI appearance.
     * @param button The button to style
     */
    public static void addAppearance(Button button){
        button.setStyle(
                "-fx-background-color: #71B3B7; " +
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +  // rounded the edges
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"

        );
    }

    /**
     * Adds hover effect to buttons.
     * Changes opacity when mouse enters/exits the button area.
     * @param button The button to add hover effect to
     */
    public static void addHover(Button button) {
        button.setOnMouseEntered(_ -> button.setStyle(
                "-fx-background-color: #4A8A8F; " + // Darker blue while hover
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"
        ));

        button.setOnMouseExited(_ -> button.setStyle(
                "-fx-background-color: #71B3B7; " + // Original blue
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"
        ));
    }

    private static final Logger logger = Logger.getLogger(Tools.class.getName());

    /**
     * Displays the game over screen when the player dies.
     * Shows "GAME OVER" text and buttons to return to a menu or restart the level.
     * @param gc GraphicsContext to draw on
     * @param stage The primary stage for menu transition
     * @param levelNumber Current level number to restart if needed
     */
    public static void displayGameOver(GraphicsContext gc, Stage stage, int levelNumber) {
        Font yoster = Font.loadFont(Tools.class.getResourceAsStream("/yoster.ttf"), 80);
        gc.setFont(yoster);
        gc.setFill(Color.LIGHTBLUE);
        gc.fillText("GAME OVER", 220, 200);
        
        // Return to menu button
        Button menuButton = new Button("Return to Main Menu");
        addAppearance(menuButton);
        addHover(menuButton);
        menuButton.setTranslateX(0);
        menuButton.setTranslateY(50);
        menuButton.setOnAction(_ -> {
            try {
                new KnightQuest().start(stage);
            } catch (IOException ex) {
                logger.severe("Failed to return to menu: " + ex.getMessage());
            }
        });
        
        // Play again button
        Button playAgainButton = new Button("Play Again");
        addAppearance(playAgainButton);
        addHover(playAgainButton);
        playAgainButton.setTranslateX(0);
        playAgainButton.setTranslateY(-20);
        playAgainButton.setOnAction(_ -> {
            try {
                if (levelNumber == 1) {
                    new Level1().start(stage);
                } else if (levelNumber == 2) {
                    new Level2().start(stage);
                }
            } catch (Exception ex) {
                logger.severe("Failed to restart level: " + ex.getMessage());
            }
        });

        // Get current scene and root pane
        Scene currentScene = stage.getScene();
        StackPane root = (StackPane) currentScene.getRoot();
        root.getChildren().addAll(menuButton, playAgainButton);
    }
}
