package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.text.Font;

/**
 * Represents a heart icon in the game's health system.
 * Hearts are used to display the player's remaining lives visually on the screen.
 * This class also handles the game over screen display when the player loses all lives.
 */
public class Hearts extends Item {
    private final Image heartImage = new Image("heart.png");

    public Hearts(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY, sizeX, sizeY);
    }

    /**
     * Renders a single heart icon on the screen.
     *
     * @param gc GraphicsContext to draw on
     * @param spawnX X coordinate to draw at
     * @param spawnY Y coordinate to draw at
     * @param sizeX Width to draw
     * @param sizeY Height to draw
     */
    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(heartImage, spawnX, spawnY, sizeX, sizeY);
    }

    /**
     * Renders the player's remaining lives as heart icons on the screen.
     * Only displays hearts up to the maximum number of hearts in the array.
     *
     * @param gc GraphicsContext to draw on
     * @param hearts Array of heart objects to render
     * @param lives Current number of lives the player has
     * @param canvasWidth Width of the game canvas
     * @param canvasHeight Height of the game canvas
     */
    public static void renderLives(GraphicsContext gc, Hearts[] hearts, int lives, double canvasWidth, double canvasHeight) {
        for (int i = 0; i < lives && i < hearts.length; i++) {
            Hearts heart = hearts[i];
            heart.show(gc, heart.spawnX, heart.spawnY, heart.sizeX, heart.sizeY);
        }
    }

    /**
     * Displays the game over screen when the player dies.
     * Uses a custom font (yoster.ttf) to render "GAME OVER" text centered on the screen.
     *
     * @param gc GraphicsContext to draw on
     */
    public static void displayGameOver(GraphicsContext gc) {
        Font yoster = Font.loadFont(Hearts.class.getResourceAsStream("/yoster.ttf"), 80);
        gc.setFont(yoster);
        gc.fillText("GAME OVER", 200, 200);
    }
}
