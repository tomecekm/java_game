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

    public boolean isColliding(Character other) {
        int xDiff = Math.abs(this.getPosX() - other.getPosX());
        int yDiff = Math.abs(this.getPosY() - other.getPosY());
        return xDiff < 50 && yDiff < 50;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }
}
