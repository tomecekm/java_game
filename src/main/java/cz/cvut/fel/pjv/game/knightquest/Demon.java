package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.logging.Logger;

public class Demon extends Character {
    private static final Logger logger = Logger.getLogger("Demon");
    public final int sizeX;
    public final int sizeY;
    private int frameIndex = 0;
    private final long frameDuration = 300_000_000;
    private long lastFrameTime = 0;
    private int lives = 2;
    private boolean alive = true;
    private long deathTime = 0;
    private final long deadPhase1Duration = 500;
    private final long deadPhase2Duration = 1000;
    private final Image deadImage1 = new Image("demonDead.png");
    private final Image deadImage2 = new Image("demonDead2.png");
    private boolean disappear = false;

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
        if(disappear){
            return;
        }
        if (!alive) {
            long elapsed = System.currentTimeMillis() - deathTime;

            if (elapsed < deadPhase1Duration) {
                gc.drawImage(deadImage1, posX, posY, sizeX, sizeY);
            } else if (elapsed < deadPhase1Duration + deadPhase2Duration) {
                gc.drawImage(deadImage2, posX, posY, sizeX, sizeY);
            }
            else {
                disappear = true;
            }
            // po 1.5 sekundě se nezobrazí nic (zmizí)
            return;
        }

        gc.drawImage(flyFrames[frameIndex], posX, posY, sizeX, sizeY);

        if (fireballActive) {
            gc.drawImage(fireball, fireballX, fireballY, 100, 30);
        }
    }


    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public boolean isAlive() {
        return alive;
    }

    public void animate() {
        if(disappear){
            return;
        }
        if (!alive) return;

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
        if (!alive) return;

        fireballX = posX - 40; // start X
        fireballY = posY  -15 + sizeY / 2; // start Y
        fireballActive = true;
    }

    public void updateFireball() {
        if (!alive) {
            fireballActive = false;
            return;
        }

        if (fireballActive) {
            fireballX -= fireballSpeed; // fly left

            // disappear
            if (fireballX < posX - 300) {
                fireballActive = false;
            }
        }
    }

    public void hitByArrow() {
        if(!alive || disappear){
            return;
        }
        lives--;
        logger.info("Demon hit by arrow. Lives remaining: " + lives);

        if (lives <= 0) {
            alive = false;
            deathTime = System.currentTimeMillis();
            logger.info("Demon defeated at position: " + posX + ", " + posY);
        }
    }
}
