package cz.cvut.fel.pjv.game.knightquest;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;

import java.io.IOException;

public class Level2 {
    private final Image level1 = new Image("level2.png");
    private final double windowHeight = 600;
    private final double windowWidth = 900;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);

    public void start(Stage stage) {
        GraphicsContext window = canvas.getGraphicsContext2D();
        window.drawImage(level1, 0, 0, windowWidth, windowHeight);

        Knight knight = new Knight(710,435,160,160,"level2.png");
        knight.spawn(window);

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, windowWidth, windowHeight);
        knight.move(scene,window);
        stage.setTitle("Knight Quest: Level 2");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
