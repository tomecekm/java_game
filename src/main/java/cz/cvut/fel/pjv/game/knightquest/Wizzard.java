package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.logging.Logger;

public class Wizzard extends Character {
    private static final Logger logger = Logger.getLogger("Wizzard");
    public final int sizeX = 50;
    public final int sizeY = 70;
    private int frameIndex = 0;
    private final long frameDuration = 250_000_000;
    private long lastFrameTime = 0;
    private int lives = 4;
    private boolean alive = true;
    private long deathTime = 0;
    private final long deathPhaseDuration = 500;
    private boolean disappear = false;
    
    // Four death images instead of two
    private final Image[] deadImages = {
        new Image("wizzardDead1.png"),
        new Image("wizzardDead2.png"),
        new Image("wizzardDead3.png")
    };

    int fireballX;
    int fireballY;
    boolean fireballActive = false;
    private final int fireballSpeed = 5;

    private final Image[] attackFrames = {
            new Image("wizzard1.png"),
            new Image("wizzard2.png"),
            new Image("wizzard3.png")
    };

    private final Image fireball = new Image("attack.png");

    public Wizzard(int spawnX, int spawnY) {
        super(spawnX, spawnY);
    }

    @Override
    public void spawn(GraphicsContext gc) {
        if(disappear){
            return;
        }
        if (!alive) {
            long elapsed = System.currentTimeMillis() - deathTime;
            // Calculate which death image to show based on elapsed time
            int deathPhase = (int)(elapsed / deathPhaseDuration);
            
            if (deathPhase < deadImages.length) {
                gc.drawImage(deadImages[deathPhase], posX, posY, sizeX, sizeY);
            }
            return;
        }

        gc.drawImage(attackFrames[frameIndex], posX, posY, sizeX, sizeY);

        if (fireballActive) {
            gc.drawImage(fireball, fireballX, fireballY, 50, 20);
        }
    }

    public boolean isAlive() {
        return alive;
    }

    public void animate() {
        if (!alive) return;

        long currentTime = System.nanoTime();
        if (currentTime - lastFrameTime > frameDuration) {
            frameIndex = (frameIndex + 1) % attackFrames.length;
            lastFrameTime = currentTime;

            // Shoot fireball at specific frame
            if (frameIndex == 2 && !fireballActive) {
                shootFireball();
            }
        }
    }

    public void shootFireball() {
        if (!alive) return;

        fireballX = posX - 40;
        fireballY = posY + sizeY / 2 - 15;
        fireballActive = true;
    }

    public void updateFireball() {
        if (!alive) {
            fireballActive = false;
            return;
        }

        if (fireballActive) {
            fireballX -= fireballSpeed;

            // disappear after certain distance
            if (fireballX < posX - 250) {
                fireballActive = false;
            }
        }
    }

    public void hitByArrow() {
        if(!alive || disappear){
            return;
        }
        lives--;
        logger.warning("Wizzard hit by arrow. Lives remaining: " + lives);

        if (lives <= 0) {
            alive = false;
            deathTime = System.currentTimeMillis();
            logger.severe("Wizzard defeated at position: " + posX + ", " + posY);
        }
    }

}
