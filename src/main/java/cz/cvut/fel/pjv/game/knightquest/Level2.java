package cz.cvut.fel.pjv.game.knightquest;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.control.Button;

import java.io.IOException;


public class Level2 {
    private final Image level2 = new Image("mapLevel2.png");
    private final double windowHeight = 600;
    private final double windowWidth = 900;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);
    private boolean gameEnded = false;
     private final Image backgroundImage = new Image("menu.png");
    private final Font myFont = Font.loadFont(getClass().getResourceAsStream("/Heraldic Shadows.otf"), 80);

    /**
     * Displays the victory screen when the level is completed.
     * Creates a new scene with a background image, victory message,
     * and a button to return to the main menu.
     *
     * @param stage The primary stage to set the end screen scene on
     */
    private void showEndScreen(Stage stage) {
        StackPane endRoot = new StackPane();
        Scene endScene = new Scene(endRoot, windowWidth, windowHeight);
        Canvas endCanvas = new Canvas(windowWidth, windowHeight);
        GraphicsContext endGC = endCanvas.getGraphicsContext2D();

        endGC.drawImage(backgroundImage, 0, 0, windowWidth, windowHeight);
        endGC.setFill(Color.web("#003366"));
        endGC.setFont(myFont);
        endGC.fillText("YOU DID IT!", 240, 140);

        Button menuButton = new Button("Return to Main Menu");
        Tools.addAppearnce(menuButton);
        Tools.addHover(menuButton);
        menuButton.setOnAction(e -> {
            try {
                new KnightQuest().start(stage);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        endRoot.getChildren().addAll(endCanvas, menuButton);
        menuButton.setTranslateX(0);
        menuButton.setTranslateY(-100);

        stage.setScene(endScene);
    }

    public void start(Stage stage) {
        GraphicsContext window = canvas.getGraphicsContext2D();
        window.drawImage(level2, 0, 0, windowWidth, windowHeight);
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, windowWidth, windowHeight);
        stage.setTitle("Knight Quest: Level 2");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        Knight knight = new Knight(763, 500, 40, 45, "mapLevel2.png", 2);
        Inventory inventory = new Inventory();
        inventory.add(new Bow(0, 0, 30, 30));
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

        Orc orc1 = new Orc(100,280,53,37);
        Orc orc2 = new Orc(650,500,53,37);
        Orc orc3 = new Orc(250,100,53,37);
        Demon demon = new Demon(300,250, 65, 50);
        Demon demon2 = new Demon(500,35, 65, 50);
        Wizzard wizard = new Wizzard(730,220);
        Princess princess = new Princess(790,90,40,60);
        knight.SetOrc(orc1);
        knight.SetOrc(orc2);
        Hearts[] hearts = new Hearts[4];
        for (int i = 0; i < 4; i++) {
            hearts[i] = new Hearts(10 + i * 40, 10, 30, 30);
        }

        new AnimationTimer(){
            @Override
            public void handle(long now){
                window.clearRect(0, 0, windowWidth, windowHeight);
                window.drawImage(level2, 0, 0, windowWidth, windowHeight);
                knight.spawn(window);

                knight.update(now);
                knight.spawn(window);
                knight.handleCollision(orc1);
                knight.handleArrowCollision(orc1);
                knight.handleCollision(orc2);
                knight.handleArrowCollision(orc2);
                knight.handleCollision(orc3);
                knight.handleArrowCollision(orc3);

                demon.animate();
                demon.updateFireball();
                demon.spawn(window);
                if (demon.fireballActive) {
                    knight.handleFireballCollision(demon.fireballX, demon.fireballY, 100, 30, demon.isAlive());
                }
                knight.handleArrowCollision(demon);

                demon2.animate();
                demon2.updateFireball();
                demon2.spawn(window);
                if (demon2.fireballActive) {
                    knight.handleFireballCollision(demon2.fireballX, demon2.fireballY, 100, 30, demon2.isAlive());
                }
                knight.handleArrowCollision(demon2);

                orc1.spawn(window);
                orc1.move(45,530,500);

                orc2.spawn(window);
                orc2.move(550,750,410);

                orc3.spawn(window);
                orc3.move(210,350,100);

                wizard.animate();
                wizard.updateFireball();
                wizard.spawn(window);
                if (wizard.fireballActive) {
                    knight.handleFireballCollision(wizard.fireballX, wizard.fireballY, 100, 30, wizard.isAlive());
                }
                knight.handleArrowCollision(wizard);

                princess.spawn(window);

                Hearts.renderLives(window, hearts, knight.getLives(), windowWidth, windowHeight);
                if (knight.death(window, windowWidth, windowHeight, 2)) {
                    this.stop();
                }

                if (Math.abs(knight.getPosX() - princess.getPosX()) < 80 &&
                        Math.abs(knight.getPosY() - princess.getPosY()) < 80) {
                   Tools.drawAnimatedMessage(window, now, Tools.princessMessage, princess.getPosX() - 70, princess.getPosY());
                }
                if (knight.endGame(princess)) {
                    gameEnded = true;
                    showEndScreen(stage);
                    this.stop();
                }
                inventory.draw(window);
            }
        }.start();
    }
}
