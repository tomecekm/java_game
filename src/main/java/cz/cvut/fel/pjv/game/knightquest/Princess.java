package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Princess extends Character{
    private final Image princess = new Image("princess.png");

    public Princess(int posX, int posY) {
        super(posX, posY);
    }

    @Override
    public void spawn(GraphicsContext gc) {
        gc.drawImage(princess,posX,posY,80,120);
    }



}
