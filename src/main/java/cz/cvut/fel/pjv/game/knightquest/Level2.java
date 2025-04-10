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


public class Level2 {
    private final Image level2 = new Image("mapLevel2.png");
    private final double windowHeight = 600;
    private final double windowWidth = 900;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);

    public void start(Stage stage) {
        GraphicsContext window = canvas.getGraphicsContext2D();
        window.drawImage(level2, 0, 0, windowWidth, windowHeight);
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, windowWidth, windowHeight);
        stage.setTitle("Knight Quest: Level 2");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        Knight knight = new Knight(763,500,40,45,"mapLevel2.png",2);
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

        Orc orc1 = new Orc(100,280,53,37);
        Orc orc2 = new Orc(650,500,53,37);
        knight.SetOrc(orc1);
        knight.SetOrc(orc2);

        new AnimationTimer(){
            @Override
            public void handle(long now){
                window.clearRect(0, 0, windowWidth, windowHeight);
                window.drawImage(level2, 0, 0, windowWidth, windowHeight);
                knight.spawn(window);

                knight.update(now);
                knight.spawn(window);

                orc1.spawn(window);
                orc1.move(45,530,500);

                orc2.spawn(window);
                orc2.move(550,780,410);
                
                inventory.draw(window);
            }
        }.start();
    }
}