package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;

public abstract class Item {

    protected final int spawnX;
    protected final int spawnY;
    protected final int sizeX;
    protected final int sizeY;

    public Item(int spawnX, int spawnY, int sizeX, int sizeY) {
        this.spawnX = spawnX;
        this.spawnY = spawnY;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
    }

    public abstract void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY);

    public int getPosX() {
        return spawnX;
    }

    public int getPosY() {
        return spawnY;
    }
}
