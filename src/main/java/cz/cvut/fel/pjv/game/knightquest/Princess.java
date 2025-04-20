package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * Represents the princess character that the player needs to rescue.
 * When the knight reaches the princess and interacts with her, the level is completed.
 */
public class Princess extends Character{
    private final int sizeX;
    private final int sizeY;
    private final Image princess = new Image("princess.png");

    public Princess(int posX, int posY,int sizeX, int sizeY) {
        super(posX, posY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
    }

    @Override
    public void spawn(GraphicsContext gc) {
        gc.drawImage(princess,posX,posY,sizeX,sizeY);
    }



}
