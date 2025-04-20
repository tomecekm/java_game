package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * Represents a key item that can be collected and used to unlock chests in the game.
 * Renders using the key.png sprite.
 */
public class Key extends Item {

    private final Image image = new Image("key.png");

    public Key(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY, sizeX, sizeY);
    }

    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(image, spawnX, spawnY, sizeX, sizeY);

    }
}
