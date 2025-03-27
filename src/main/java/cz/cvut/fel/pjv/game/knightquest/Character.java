package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;

public abstract class Character {
    protected int posX;
    protected int posY;

    public Character(int posX,int posY) {
        this.posX = posX;
        this.posY = posY;
    }

    public abstract void spawn(GraphicsContext gc);

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }
}
