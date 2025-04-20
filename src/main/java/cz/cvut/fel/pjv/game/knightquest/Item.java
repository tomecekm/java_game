package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;

/**
 * Abstract base class for all collectible items in the Knight Quest game.
 * Provides common functionality for position management and rendering.
 * Parent class for items like Bow, Stick, Key, and Hearts.
 */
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
