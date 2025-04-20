package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * Represents a web item that can be collected and combined with a Stick
 * to craft a Bow for ranged combat.
 */
public class Web extends Item{

    private final Image image = new Image("web.png");

    public Web(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY,sizeX, sizeY);
    }

    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(image,spawnX,spawnY,sizeX,sizeY);
    }
}
