package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;

public abstract class Character {
    protected int spawnX;
    protected int spawnY;

    public Character(int spawnX,int spawnY) {
        this.spawnX = spawnX;
        this.spawnY = spawnY;
    }

    public abstract void spawn(GraphicsContext gc);





}
