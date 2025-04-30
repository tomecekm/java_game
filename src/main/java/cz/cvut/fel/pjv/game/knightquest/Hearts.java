package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import java.util.logging.Logger;

/**
 * Represents a heart icon in the game's health system.
 * Hearts are used to display the player's remaining lives visually on the screen.
 * This class also handles the game over screen display when the player loses all lives.
 */
public class Hearts extends Item {
    private final Image heartImage = new Image("heart.png");
    private static boolean isPulsing = false;
    private static Thread pulseThread;
    private static double opacity = 1.0;
    private static final Logger logger = Logger.getLogger("Hearts");

    public Hearts(int posX, int posY, int sizeX, int sizeY) {
        super(posX, posY, sizeX, sizeY);
        // Spustíme pulzující vlákno pouze jednou při vytvoření prvního srdíčka
        if (pulseThread == null) {
            startPulseEffect();
        }
    }

    private void startPulseEffect() {
        isPulsing = true;
        pulseThread = new Thread(() -> {
            boolean increasing = false;
            while (isPulsing) {
                try {
                    if (increasing) {
                        opacity += 0.1;
                        if (opacity >= 1.0) {
                            opacity = 1.0;
                            increasing = false;
                        }
                    } else {
                        opacity -= 0.1;
                        if (opacity <= 0.3) {
                            opacity = 0.3;
                            increasing = true;
                        }
                    }
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        pulseThread.setDaemon(true);
        pulseThread.start();
        logger.info("Heart pulse effect thread started");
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
        gc.setGlobalAlpha(opacity);
        for (int i = 0; i < lives && i < hearts.length; i++) {
            Hearts heart = hearts[i];
            heart.show(gc, heart.spawnX, heart.spawnY, heart.sizeX, heart.sizeY);
        }
        gc.setGlobalAlpha(1.0); // Vrátíme průhlednost na normál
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

    public static void stopPulseEffect() {
        isPulsing = false;
        if (pulseThread != null) {
            pulseThread.interrupt();
        }
    }
}
