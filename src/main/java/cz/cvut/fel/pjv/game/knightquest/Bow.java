package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * Represents a bow weapon that can be collected and used by the Knight.
 * The bow allows the Knight to shoot arrows at enemies from a distance.
 * It is crafted by combining a Stick and a Web item in the game.
 */
public class Bow extends Item {
    private final Image image = new Image("bow.png");

    public Bow(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY, sizeX, sizeY);
    }

    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(image, spawnX, spawnY, sizeX, sizeY);
    }
}
