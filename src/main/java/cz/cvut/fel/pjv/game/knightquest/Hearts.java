package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.text.Font;

public class Hearts extends Item {
    private final Image heartImage = new Image("heart.png");

    public Hearts(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY, sizeX, sizeY);
    }

    @Override
    public void show(GraphicsContext gc) {
        gc.drawImage(heartImage, spawnX, spawnY, sizeX, sizeY);
    }

    // Pomocná metoda pro zobrazení všech srdcí a případně GAME OVER
    public static void renderLives(GraphicsContext gc, Hearts[] hearts, int lives, double canvasWidth, double canvasHeight) {
        for (int i = 0; i < lives && i < hearts.length; i++) {
            hearts[i].show(gc);
        }
    }

    public static void displayGameOver(GraphicsContext gc, double canvasWidth, double canvasHeight) {
        Font yoster = Font.loadFont(Hearts.class.getResourceAsStream("/yoster.ttf"), 80);
        gc.setFont(yoster);
        gc.fillText("GAME OVER", canvasWidth / 2 - 250, canvasHeight / 2);
    }
}
