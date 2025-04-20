package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import java.util.logging.Logger;

/**
 * Represents an Orc enemy in the game that moves back and forth within defined boundaries.
 * The Orc can be killed by the knight's arrows and has walking animations.
 */
public class Orc extends Character {
    private static final Logger logger = Logger.getLogger("Orc");
    public final int sizeX;
    public final int sizeY;
    private int direction = 1;
    private int frameIndex = 0;
    private long lastFrameTime = 0;
    private final double speed = 0.7;
    protected double posXdouble;
    private final long frameDuration = 450_000_000;
    private Image[] walkFrames;
    private boolean alive = true;
    private final Image[] walkRightFrames = {
            new Image("walkframe1.png"),
            new Image("walkframe2.png")
    };
    private final Image[] walkLeftFrames = {
            new Image("walkframe1rev.png"),
            new Image("walkframe2rev.png")
    };
    private final Image deadImage = new Image("orcDead.png");

    /**
     * Creates a new Orc at the specified position with given dimensions.
     * @param posX Initial X coordinate
     * @param posY Initial Y coordinate
     * @param sizeX Width of the orc
     * @param sizeY Height of the orc
     */
    public Orc(int posX, int posY, int sizeX, int sizeY) {
        super(posX, posY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.posXdouble = posX * 1.0;
        this.walkFrames = walkRightFrames;
    }


    /**
     * Renders the orc on the screen. Shows dead image if orc is not alive,
     * otherwise shows current walking animation frame.
     * @param gc GraphicsContext to draw on
     */
    @Override
    public void spawn(GraphicsContext gc) {
        if (!alive) {
            gc.drawImage(deadImage, posX, posY, 70, 50);
            return;
        }
        gc.drawImage(walkFrames[frameIndex], posX, posY, sizeX, sizeY);
    }

    public void setAlive(boolean alive) {
        if (this.alive && !alive) {
            logger.warning("Orc defeated at position: " + posX + ", " + posY);
        }
        this.alive = alive;
    }


    /**
     * Updates orc's position and animation within specified boundaries.
     * Orc moves back and forth between border1 and border2 at specified Y coordinate.
     * @param border1 Left movement boundary
     * @param border2 Right movement boundary
     * @param borderY Fixed Y coordinate for movement
     */
    public void move(int border1, int border2, int borderY) {
        if(!alive) return;

            posXdouble += direction * speed;
            posX = (int) posXdouble;
            posY = borderY;

            if (posX <= border1 || posX >= border2) {
                direction *= -1;
                walkFrames = (direction == 1) ? walkRightFrames : walkLeftFrames;
            }
        long currentTime = System.nanoTime();
        if (currentTime - lastFrameTime > frameDuration) {
            frameIndex = (frameIndex + 1) % walkFrames.length;
            lastFrameTime = currentTime;
        }
    }

    public boolean isAlive() {
        return alive;
    }
}
