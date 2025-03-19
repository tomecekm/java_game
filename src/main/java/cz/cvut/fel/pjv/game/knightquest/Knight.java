package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.Scene;

public class Knight extends Character {
    private int health;
    private final int sizeX;
    private final int sizeY;
    private final Image knight = new Image("knightmenu1.png");
    private final Image background; // Dynamic map

    public Knight(int spawnX, int spawnY, int sizeX, int sizeY, String backgroundPath) {
        super(spawnX, spawnY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.background = new Image(backgroundPath); // load the right map for walking animation
    }

    @Override
    public void spawn(GraphicsContext gc) {
        gc.drawImage(knight, spawnX, spawnY, sizeX, sizeY);
    }

    public void move(Scene scene, GraphicsContext gc) {
        scene.setOnKeyPressed((KeyEvent event) -> {
            if (event.getCode() == KeyCode.UP) {
                spawnY -= 10;
            } else if (event.getCode() == KeyCode.DOWN) {
                spawnY += 10;
            } else if (event.getCode() == KeyCode.LEFT) {
                spawnX -= 10;
            } else if (event.getCode() == KeyCode.RIGHT) {
                spawnX += 10;
            }

            gc.clearRect(0, 0, 900, 600); // clear the whole window
            gc.drawImage(background, 0, 0, 900, 600); // again redraw right map.png
            spawn(gc); // draw knight on new position
        });
    }
    // TODO: Add animation to walking
}
