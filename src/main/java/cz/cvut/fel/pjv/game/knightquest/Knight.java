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

    private long lastUpdate = 0;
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

        // If knight is moving, every 100ms update his frameIndex -> create animation of walking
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
        }

    }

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

    private boolean willCollide(int x, int y, int otherX, int otherY, int otherWidth, int otherHeight) {
        return x + sizeX > otherX &&
                x < otherX + otherWidth &&
                y + sizeY > otherY &&
                y < otherY + otherHeight;
    }

    public boolean death(GraphicsContext gc, double w, double h) {
        if (lives <= 0) {
            if (!isDead) {
                die();
                deathTime = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - deathTime > 1000) {
                Hearts.displayGameOver(gc);
                return true;
            }
        }
        return false;
    }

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
    
    public boolean endGame(Princess princess) {
        int distanceX = Math.abs(posX - princess.getPosX());
        int distanceY = Math.abs(posY - princess.getPosY());

        return distanceX <= PRINCESS_INTERACTION_DISTANCE &&
               distanceY <= PRINCESS_INTERACTION_DISTANCE && 
               pressedKeys.contains(KeyCode.E);
    }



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

