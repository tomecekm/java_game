package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;

/**
 * Abstract base class for all game characters in Knight Quest.
 * Provides common functionality for position management and collision detection.
 * Parent class for Knight, Orc, Demon, Princess, and Wizzard.
 */
public abstract class Character {
    protected int posX;
    protected int posY;

    public Character(int posX,int posY) {
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * Abstract method that must be implemented by all game characters.
     * Handles the rendering of the character on the game canvas.
     * @param gc GraphicsContext used for drawing the character
     */
    public abstract void spawn(GraphicsContext gc);

    /**
     * Gets the character's current X position.
     * @return Current X coordinate
     */
    public int getPosX() {
        return posX;
    }

    /**
     * Gets the character's current Y position.
     * @return Current Y coordinate
     */
    public int getPosY() {
        return posY;
    }

    /**
     * Checks if this character is colliding with another character.
     * Uses a simple rectangular collision detection with a fixed size of 50x50 pixels.
     * @param other The other character to check collision with
     * @return true if characters are colliding, false otherwise
     */
    public boolean isColliding(Character other) {
        int xDiff = Math.abs(this.getPosX() - other.getPosX());
        int yDiff = Math.abs(this.getPosY() - other.getPosY());
        return xDiff < 60 && yDiff < 60;
    }

    /**
     * Sets the character's X position.
     * @param posX New X coordinate
     */
    public void setPosX(int posX) {
        this.posX = posX;
    }

    /**
     * Sets the character's Y position.
     * @param posY New Y coordinate
     */
    public void setPosY(int posY) {
        this.posY = posY;
    }
}
