package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;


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
