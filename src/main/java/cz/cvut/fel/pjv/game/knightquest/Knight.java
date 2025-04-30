package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;

public class Knight extends Character {
    private final int sizeX;
    private final int sizeY;
    private final Image background;
    private final int[][] currentMap;
    private boolean isDead = false;
    private final int SPEED = 2;
    private final Image hurtImage = new Image("knighthurt2.png");
    private final Image deadImage = new Image("knightdead.png");
    private boolean hurt = false;
    private long hurtStartTime = 0;
    private int lives = 4;
    private long deathTime = 0;
    private long lastHitTime = 0;
    private int arrowX;
    private int arrowY;
    private boolean arrowActive = false;
    private final int arrowSpeed = 5;
    private final Image arrowRight = new Image("arrowRight.png");
    private final Image arrowLeft = new Image("arrowLeft.png");
    private final Image arrowUp = new Image("arrowUp.png");
    private final Image arrowDown = new Image("arrowDown.png");
    private Image currentArrowImage = arrowRight;
    private int lastDirectionX = 1;
    private int lastDirectionY = 0;
    private int arrowDirX;
    private int arrowDirY;
    private long lastUpdate = 0;
    private static final Logger logger = Logger.getLogger("Knight");

    private Inventory inventory;
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    private final Image[] walkFrames = {
            new Image("knightwalk1.png"),
            new Image("knightwalk2.png"),
            new Image("knightwalk3.png"),
            new Image("knightwalk4.png"),
            new Image("knightwalk5.png"),
            new Image("knightwalk6.png"),
            new Image("knightwalk7.png"),
            new Image("knightwalk8.png")
    };

    private int frameIndex = 0;
    protected final Set<KeyCode> pressedKeys = new HashSet<>(); // for storing pressed keys

    public Knight(int posX, int posY, int sizeX, int sizeY, String backgroundPath, int level) {
        super(posX, posY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.background = new Image(backgroundPath);
        if(level == 1){
            currentMap = Tools.map1;
        }
        else {
            currentMap = Tools.map2;
        }
    }

    @Override
    public void spawn(GraphicsContext gc) {
        if (hurt && System.currentTimeMillis() - hurtStartTime < 300) {
            gc.drawImage(hurtImage, posX, posY, sizeX, sizeY);
        }
        else if (isDead) {
            gc.drawImage(deadImage, posX, posY, 40, 27);
        }
        else {
            hurt = false;
            gc.drawImage(walkFrames[frameIndex], posX, posY, sizeX, sizeY);
        }
        if (arrowActive) {
            if (arrowDirY != 0) {
                gc.drawImage(currentArrowImage, arrowX, arrowY, 20, 40); // UP/DOWN
            } else {
                gc.drawImage(currentArrowImage, arrowX, arrowY, 40, 20); // LEFT/RIGHT
            }
        }

    }
    /**
     * Checks if a position is walkable on the current map.
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the position is walkable (tile value is 1)
     */
    private boolean isWalkable(int x, int y) {
        int tileX = x / 30;
        int tileY = y / 30;
        if (tileX < 0 || tileX >= 30 || tileY < 0 || tileY >= 30) return false;
        return currentMap[tileY][tileX] == 1;
    }

    public void registerInput(KeyEvent event) {
        pressedKeys.add(event.getCode());
    }

    public void unregisterInput(KeyEvent event) {
        pressedKeys.remove(event.getCode());
    }

    private Orc orc;
    public void SetOrc(Orc orc) {
        this.orc = orc;
    }


    /**
     * Updates the knight's position and state based on current input and game state.
     * Handles movement, animation frames, and arrow positioning.
     * @param now Current time in nanoseconds, used for animation timing
     */
    public void update(long now) {
        if (isDead) return;
        boolean moving = false;
        int newX = posX;
        int newY = posY;

        if (pressedKeys.contains(KeyCode.UP) || pressedKeys.contains(KeyCode.W)) {
            newY -= SPEED;
            lastDirectionX = 0;
            lastDirectionY = -1;
            moving = true;
        }
        if (pressedKeys.contains(KeyCode.DOWN) || pressedKeys.contains(KeyCode.S)) {
            newY += SPEED;
            lastDirectionX = 0;
            lastDirectionY = 1;
            moving = true;
        }
        if (pressedKeys.contains(KeyCode.LEFT) || pressedKeys.contains(KeyCode.A)) {
            newX -= SPEED;
            lastDirectionX = -1;
            lastDirectionY = 0;
            moving = true;
        }
        if (pressedKeys.contains(KeyCode.RIGHT) || pressedKeys.contains(KeyCode.D)) {
            newX += SPEED;
            lastDirectionX = 1;
            lastDirectionY = 0;
            moving = true;
        }
        boolean collidesWithOrc = orc.isAlive() && willCollide(newX, newY, orc.getPosX(), orc.getPosY(), orc.sizeX, orc.sizeY);
        if (isWalkable(newX, newY) && (!collidesWithOrc)) {
            posX = newX;
            posY = newY;
        }

        // If knight is moving, every 100 ms update his frameIndex -> create animation of walking
        if (moving) {
            if (now - lastUpdate >= 100_000_000){
                frameIndex = (frameIndex + 1) % walkFrames.length;
                lastUpdate = now;
            }
        }
        else {
            frameIndex = 0;
        }

        if (arrowActive) {
            arrowX += arrowDirX * arrowSpeed;
            arrowY += arrowDirY * arrowSpeed;

            if (arrowX < 0 || arrowX > 900 || arrowY < 0 || arrowY > 600) {
                arrowActive = false;
            }

            // Check if the arrow hits a wall by checking a point slightly ahead in its path
            int checkX = arrowX + arrowDirX * 5;
            int checkY = arrowY + arrowDirY * 5;
            if (!isWalkable(checkX, checkY)) {
                arrowActive = false;
            }
        }

    }

    /**
     * Checks if the knight is within interaction distance of an item.
     * @param item The item to check distance to
     * @param keycode The key that must be pressed for interaction
     * @return true if the knight is close enough and the specified key is pressed
     */
    public boolean isCloseTo(Item item, KeyCode keycode){
        int x = Math.abs(posX - item.getPosX());
        int y = Math.abs(posY - item.getPosY());
        return x <= 10 && y <= 30 && pressedKeys.contains(keycode);
    }

    public void hurt() {
        logger.info("Knight hurt. Lives remaing: " + getLives());
        hurt = true;
        hurtStartTime = System.currentTimeMillis();
    }

    public void die(){
        logger.severe("Knight died. Ending game...");
        isDead = true;
    }

    /**
     * Checks if two rectangles (hitboxes) will collide.
     * @param x First rectangle's X coordinate
     * @param y First rectangle's Y coordinate
     * @param otherX Second rectangle's X coordinate
     * @param otherY Second rectangle's Y coordinate
     * @param otherWidth Second rectangle's width
     * @param otherHeight Second rectangle's height
     * @return true if the rectangles overlap
     */
    private boolean willCollide(int x, int y, int otherX, int otherY, int otherWidth, int otherHeight) {
        return x + sizeX > otherX &&
                x < otherX + otherWidth &&
                y + sizeY > otherY &&
                y < otherY + otherHeight;
    }

    /**
     * Checks if the knight has died and handles game over state.
     * @param gc GraphicsContext to draw game over screen
     * @param w Window width
     * @param h Window height
     * @return true if game should end due to knight's death
     */
    public boolean death(GraphicsContext gc, double w, double h) {
        if (lives <= 0) {
            if (!isDead) {
                die();
                deathTime = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - deathTime > 1000) {
                //Tools.displayGameOver(gc);
                return true;
            }
        }
        return false;
    }

    /**
     * Handles collision between the knight and other characters (enemies).
     * Reduces knight's lives if collision occurs and enough time has passed since last hit.
     * @param character The character to check collision with
     */
    public void handleCollision(Character character) {
        if (character instanceof Orc orc && !orc.isAlive()) return;
        if (character instanceof Demon demon && !demon.isAlive()) return;
        if (isColliding(character)) {
            long nowMillis = System.currentTimeMillis();
            if (nowMillis - lastHitTime > 1000) {
                if (lives > 0) {
                    lives--;
                    hurt();
                }
                lastHitTime = nowMillis;
            }
        }
    }

    public int getLives() {
        return lives;
    }

    /**
     * Handles collision between the knight and demon's fireball.
     * @param fireballX X coordinate of the fireball
     * @param fireballY Y coordinate of the fireball
     * @param fireballWidth Width of the fireball hitbox
     * @param fireballHeight Height of the fireball hitbox
     * @param demonAlive Whether the demon that shot the fireball is still alive
     */
    public void handleFireballCollision(int fireballX, int fireballY, int fireballWidth, int fireballHeight, boolean demonAlive) {
        if (isDead || !demonAlive) return;

        // Adjust hitbox size and position
        int adjustedFireballWidth = 40;  // Reduced from 100
        int adjustedFireballHeight = 20; // Reduced from 30
        int adjustedFireballY = fireballY + 5; // Shift hitbox up slightly

        long nowMillis = System.currentTimeMillis();
        if (willCollide(posX, posY, fireballX, adjustedFireballY, adjustedFireballWidth, adjustedFireballHeight) &&
                nowMillis - lastHitTime > 1000) {

            if (lives > 0) {
                lives--;
                hurt();
            }
            lastHitTime = nowMillis;
        }
    }

    /**
     * Makes the knight shoot an arrow in the last moved direction.
     * Only works if the knight has a bow in their inventory.
     */
    public void shoot() {
        if(!inventory.containsItem(Bow.class)){
            logger.warning("Attempted to shoot without a bow");
            return;
         }
        if (!arrowActive) {
            logger.info("Knight fired an arrow");
            arrowX = posX + sizeX / 2;
            arrowY = posY + sizeY / 2;

            arrowDirX = lastDirectionX;
            arrowDirY = lastDirectionY;

            if (arrowDirX == 1) currentArrowImage = arrowRight;
            else if (arrowDirX == -1) currentArrowImage = arrowLeft;
            else if (arrowDirY == -1) currentArrowImage = arrowUp;
            else if (arrowDirY == 1) currentArrowImage = arrowDown;

            arrowActive = true;
        }
    }

    /**
     * Handles collision between the knight's arrow and other characters.
     * @param character The character to check arrow collision with
     */
    public void handleArrowCollision(Character character) {
        if (!arrowActive || character == null) return;

        int arrowWidth = (arrowDirY != 0) ? 20 : 40;
        int arrowHeight = (arrowDirY != 0) ? 40 : 20;

        boolean hit = arrowX + arrowWidth > character.getPosX() &&
                arrowX < character.getPosX() + 50 &&
                arrowY + arrowHeight > character.getPosY() &&
                arrowY < character.getPosY() + 50;

        if (hit) {
            arrowActive = false;


            if (character instanceof Orc orc) {
                orc.setAlive(false);
            } else if (character instanceof Demon demon) {
                demon.hitByArrow();
            } else if (character instanceof Wizzard wizard) {
                wizard.hitByArrow();
            }
        }
    }

    private final int PRINCESS_INTERACTION_DISTANCE = 80;
    
    /**
     * Checks if the game should end based on knight's proximity to princess.
     * @param princess The princess character to check distance to
     * @return true if knight is close enough to princess and E key is pressed
     */
    public boolean endGame(Princess princess) {
        int distanceX = Math.abs(posX - princess.getPosX());
        int distanceY = Math.abs(posY - princess.getPosY());

        return distanceX <= PRINCESS_INTERACTION_DISTANCE &&
               distanceY <= PRINCESS_INTERACTION_DISTANCE && 
               pressedKeys.contains(KeyCode.E);
    }


    /**
     * For testing purposes only.
     */
    public void mocHurt() {
        if (lives > 0) {
            lives--;
            hurt();
        }
        if (lives <= 0) {
            die();
        }
    }
}

