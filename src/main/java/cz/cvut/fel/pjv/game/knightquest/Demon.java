package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.logging.Logger;

/**
 * Represents a Demon enemy in the game that can shoot fireballs and has two lives.
 * The Demon features flying animations, death animations, and can attack the player with fireballs.
 * It takes two arrow hits to defeat and has a two-phase death animation before disappearing.
 */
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

    /**
     * Renders the demon on the screen. Handles different visual states:
     * - Normal state: Shows flying animation
     * - Death state: Shows two-phase death animation
     * - Disappeared state: Shows nothing
     * Also renders active fireballs.
     * @param gc GraphicsContext to draw on
     */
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

    /**
     * Updates the demon's animation state and triggers fireball attacks.
     * Fireball is shot at animation frame 3.
     */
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

    /**
     * Initiates a fireball attack from the demon's position.
     * Fireball starts slightly to the left of the demon.
     */
    public void shootFireball() {
        if (!alive) return;

        fireballX = posX - 40; // start X
        fireballY = posY  -15 + sizeY / 2; // start Y
        fireballActive = true;
    }

    /**
     * Updates the fireball's position and checks if it should disappear.
     * Fireball moves left at a constant speed and disappears after traveling 300 pixels.
     */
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

    /**
     * Handles the demon being hit by an arrow.
     * Demon has 2 lives and dies after taking 2 hits.
     * Logs hits and death events.
     */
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
