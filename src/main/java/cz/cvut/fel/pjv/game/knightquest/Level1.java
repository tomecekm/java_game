package cz.cvut.fel.pjv.game.knightquest;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import java.util.Arrays;
import javafx.scene.input.MouseEvent;

public class Level1 {
    private final Image level1 = new Image("mapLevel1.png");
    private final double windowHeight = 600;
    private final double windowWidth = 900;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);
    
    // Add constants for the transition area
    private final int TRANSITION_X = 760;
    private final int TRANSITION_Y = 50;
    private final int TRANSITION_AREA = 50;

    private boolean checkLevelTransition(Knight knight) {
        return knight.getPosX() >= TRANSITION_X && 
               knight.getPosY() <= TRANSITION_Y && 
               knight.pressedKeys.contains(KeyCode.E);
    }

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
        Demon demon = new Demon(740,400, 65, 50);
        Knight knight = new Knight(63,540,40,45,"mapLevel1.png",1);
        Inventory inventory = new Inventory();
        knight.setInventory(inventory);
        scene.setOnKeyPressed(event -> {
            knight.registerInput(event);

            if (event.getCode() == KeyCode.I) {
                inventory.toggle();
            } else if (event.getCode() == KeyCode.SPACE) {
                knight.shoot();
            }
        });

        scene.setOnMouseClicked((MouseEvent event) -> {
            inventory.handleClick(event.getSceneX(), event.getSceneY());
        });


        scene.setOnKeyReleased(knight::unregisterInput);

        knight.SetOrc(orc);
        Chest chest1 = new Chest(235, 410, 40, 40, Arrays.asList(
                new Key(0,0,30,30)
        ),false);

        Chest chest2 = new Chest(68, 100, 40, 40, Arrays.asList(
                new Web(0, 0, 30, 30),
                new Stick(0, 0, 30, 30)
        ),true);

        Hearts[] hearts = new Hearts[4];
        for (int i = 0; i < 4; i++) {
            hearts[i] = new Hearts(10 + i * 40, 10, 30, 30);
        }

        new AnimationTimer() {
            @Override
            public void handle(long now) {
                window.clearRect(0, 0, windowWidth, windowHeight);
                window.drawImage(level1, 0, 0, windowWidth, windowHeight);

                // Add level transition check
                if (checkLevelTransition(knight)) {
                    Hearts.stopPulseEffect();
                    this.stop();
                    GameProgress progress = GameProgress.loadProgress();
                    progress.setLevel1Completed();  // Uložíme dokončení levelu
                    new Level2().start(stage);
                    return;
                }

                /*// Draw transition hint when knight is near the area
                if (knight.getPosX() >= TRANSITION_X && knight.getPosY() <= TRANSITION_Y) {
                    window.setFill(javafx.scene.paint.Color.WHITE);
                    window.setFont(new javafx.scene.text.Font(14));
                    window.fillText("Press 'E' to enter Level 2", TRANSITION_X - 100, TRANSITION_Y + 20);
                }*/
                orc.spawn(window);
                orc.move(55,550,280);

                demon.animate();
                demon.updateFireball();
                demon.spawn(window);
                if (demon.fireballActive) {
                    knight.handleFireballCollision(demon.fireballX, demon.fireballY, 100, 30, demon.isAlive());
                }

                chest2.update(window, knight, inventory);
                chest1.update(window, knight, inventory);

                knight.update(now);
                knight.spawn(window);
                knight.handleCollision(orc);
                knight.handleCollision(demon);
                knight.handleArrowCollision(orc);
                knight.handleArrowCollision(demon);
                if (knight.death(window, windowWidth, windowWidth)) {
                    this.stop();
                }

                Hearts.renderLives(window, hearts, knight.getLives(), windowWidth, windowHeight);
                inventory.draw(window);
            }
        }.start();

    }
}
