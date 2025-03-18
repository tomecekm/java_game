package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Princess extends Character{
    private final Image princess = new Image("princess.png");

    public Princess(int spawnX, int spawnY) {
        super(spawnX, spawnY);
    }

    @Override
    public void spawn(GraphicsContext gc) {
        gc.drawImage(princess,spawnX,spawnY,80,120);
    }

}
