package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.Scene;
import java.util.HashSet;
import java.util.Set;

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

    private final Image idleImage = new Image("knightmenu1.png");
    private int frameIndex = 0;
    private final Set<KeyCode> pressedKeys = new HashSet<>();

    // Array for collisions in level2
    private final int[][] map1 = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };
    // Array for collisions in level2
    private final int[][] map2 = {
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0}
    };

    public Knight(int posX, int posY, int sizeX, int sizeY, String backgroundPath, int level) {
        super(posX, posY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.background = new Image(backgroundPath);
        if(level == 1){
            currentMap = map1;
        }
        else {
            currentMap = map2;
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
    }
    private boolean isWalkable(int x, int y) {
        int tileX = x / 30;
        int tileY = y / 30;
        if (tileX < 0 || tileX >= 30 || tileY < 0 || tileY >= 30) return false;
        return currentMap[tileY][tileX] == 1;
    }

    public void enableControls(Scene scene) {
        scene.setOnKeyPressed((KeyEvent event) -> pressedKeys.add(event.getCode()));
        scene.setOnKeyReleased((KeyEvent event) -> pressedKeys.remove(event.getCode()));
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

        if (pressedKeys.contains(KeyCode.UP)) {
            newY -= SPEED;
            moving = true;
        }
        if (pressedKeys.contains(KeyCode.DOWN)) {
            newY += SPEED;
            moving = true;
        }
        if (pressedKeys.contains(KeyCode.LEFT)) {
            newX -= SPEED;
            moving = true;
        }
        if (pressedKeys.contains(KeyCode.RIGHT)) {
            newX += SPEED;
            moving = true;
        }

        if (isWalkable(newX, newY) && !willCollide(newX, newY)) {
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

    }

    public boolean isCloseTo(Item item, KeyCode keycode){
        int x = Math.abs(posX - item.getPosX());
        int y = Math.abs(posY - item.getPosY());
        // DEBUG:  System.out.println("x: " + x + " y: " + y + " pressed: " + pressedKeys.contains(keycode));
        return x <= 10 && y <= 30 && pressedKeys.contains(keycode);
    }

    public void hurt() {
        hurt = true;
        hurtStartTime = System.currentTimeMillis();
    }

    public void die(){
        isDead = true;
    }

    private boolean willCollide(int x, int y) {
        return x + sizeX > orc.getPosX() &&
                x < orc.getPosX() + orc.sizeX &&
                y + sizeY > orc.getPosY() &&
                y < orc.getPosY() + orc.sizeY;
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

    public void handleFireballCollision(int fireballX, int fireballY, int fireballWidth, int fireballHeight) {
        if (isDead) return;
        boolean collided = posX + sizeX > fireballX &&
                posX < fireballX + fireballWidth &&
                posY + sizeY > fireballY &&
                posY < fireballY + fireballHeight;

        long nowMillis = System.currentTimeMillis();
        if (collided && nowMillis - lastHitTime > 1000) {
            if (lives > 0) {
                lives--;
                hurt();
            }
            lastHitTime = nowMillis;
        }
    }

}

