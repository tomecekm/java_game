package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Stick extends Item{

    private final Image image = new Image("stick.png");

    public Stick(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY, sizeX ,sizeY);
    }

    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(image,spawnX,spawnY,sizeX,sizeY);
    }
}
