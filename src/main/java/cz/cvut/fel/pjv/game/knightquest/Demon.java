package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Demon extends Character {
    public final int sizeX;
    public final int sizeY;
    private int frameIndex = 0;
    private final long frameDuration = 300_000_000;
    private long lastFrameTime = 0;

    int fireballX;
    int fireballY;
    boolean fireballActive = false;
    private final int fireballSpeed = 3;

    private final Image[] flyFrames = {
            new Image("demonfly1.png"),
            new Image("demonfly2.png"),
            new Image("demonfly3.png"),
            new Image("demonfly4.png"),
            new Image("demonfly5.png")
    };

    private final Image fireball = new Image("fireball.png");

    public Demon(int posX, int posY, int sizeX, int sizeY) {
        super(posX, posY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
    }

    @Override
    public void spawn(GraphicsContext gc) {
        // Vykresli démona
        gc.drawImage(flyFrames[frameIndex], posX, posY, sizeX, sizeY);

        // Vykresli ohnivou kouli pokud je aktivní
        if (fireballActive) {
            gc.drawImage(fireball, fireballX, fireballY, 100, 30);
        }
    }

    public void animate() {
        long currentTime = System.nanoTime();
        if (currentTime - lastFrameTime > frameDuration) {
            frameIndex = (frameIndex + 1) % flyFrames.length;
            lastFrameTime = currentTime;

            // vystřel ohnivou kouli při určitém snímku
            if (frameIndex == 3 && !fireballActive) {
                shootFireball();
            }
        }
    }

    public void shootFireball() {
        fireballX = posX - 40; // start X
        fireballY = posY  -15 + sizeY / 2; // start Y
        fireballActive = true;
    }

    public void updateFireball() {
        if (fireballActive) {
            fireballX -= fireballSpeed; // fly left

            // disappear
            if (fireballX < posX - 200) {
                fireballActive = false;
            }
        }
    }
}
