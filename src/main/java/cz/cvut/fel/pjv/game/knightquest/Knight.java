package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Knight extends Character {
    private int health;
    private final Image knight = new Image("knightmenu1.png");

    public Knight(int spawnX, int spawnY) {
        super(spawnX, spawnY);
    }

    @Override
    public void spawn(GraphicsContext gc) {
        gc.drawImage(knight,spawnX,spawnY,300,300);

    }
}
