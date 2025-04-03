package cz.cvut.fel.pjv.game.knightquest;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;


public class Level1 {
    private final Image level1 = new Image("mapLevel1.png");
    private final double windowHeight = 600;
    private final double windowWidth = 900;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);
    static int knightLives = 4;
    static boolean recentlyHit = false;
    static long lastHitTime = 0;

    public void start(Stage stage) {
        GraphicsContext window = canvas.getGraphicsContext2D();
        window.drawImage(level1, 0, 0, windowWidth, windowHeight);
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, windowWidth, windowHeight);
        stage.setTitle("Knight Quest: Level 1");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        Orc orc = new Orc(100,280,53,37);
        Knight knight = new Knight(63,540,40,45,"mapLevel1.png",1);
        knight.enableControls(scene);

        Chest chest = new Chest(68,100,40,40);
        Chest chest2 = new Chest(235,410,40,40);

        Hearts[] hearts = new Hearts[4];
        for (int i = 0; i < 4; i++) {
            hearts[i] = new Hearts(10 + i * 40, 10, 30, 30); // x = 10, 50, 90, 130
        }

        new AnimationTimer() {
            boolean opened = false;
            @Override
            public void handle(long now) {
                window.clearRect(0, 0, windowWidth, windowHeight);
                window.drawImage(level1, 0, 0, windowWidth, windowHeight);
                orc.spawn(window);
                orc.move(55,550);
                if ((knight.isCloseTo(chest2, KeyCode.E) || opened)) {
                    chest2.showOpened(window);
                    //chest.drawAnimatedMessage(window,now);
                    opened = true;
                }
                else {
                    chest2.show(window);
                }
                chest.show(window);
                knight.update(now);
                knight.spawn(window);
                if (knight.isColliding(orc)) {
                    long nowMillis = System.currentTimeMillis();
                    if (!recentlyHit || nowMillis - lastHitTime > 1000) { // cooldown 1s
                        if (knightLives > 0) {
                            knightLives--;
                        }
                        lastHitTime = nowMillis;
                        recentlyHit = true;
                    }
                } else {
                    recentlyHit = false;
                }
                Hearts.renderLives(window, hearts, knightLives, windowWidth, windowHeight);
                if (knightLives <= 0) {
                    this.stop();
                    Hearts.displayGameOver(window, windowWidth, windowHeight);
                    return;
                }


            }
        }.start();

    }
}
