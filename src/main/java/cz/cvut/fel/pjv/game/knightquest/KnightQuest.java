package cz.cvut.fel.pjv.game.knightquest;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.io.IOException;

public class KnightQuest extends Application {
    private final Image backgroundImage = new Image(getClass().getResourceAsStream("/cz/cvut/fel/pjv/game/knightquest/menu.png"));
    private final Font myFont = Font.loadFont(getClass().getResourceAsStream("/cz/cvut/fel/pjv/game/knightquest/Heraldic Shadows.otf"), 80);

    @Override
    public void start(Stage stage) throws IOException {
        final double windowHeight = 600;
        final double windowWidth = 700;

        Canvas canvas = new Canvas(windowWidth, windowHeight);

        GraphicsContext window = canvas.getGraphicsContext2D();
        window.drawImage(backgroundImage, 0, 0, windowWidth, windowHeight);

        GraphicsContext text = canvas.getGraphicsContext2D();
        text.setFill(Color.web("#003366"));
        text.setFont(myFont);
        text.fillText("Knight Quest", 150, 200);

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, windowWidth, windowHeight);

        stage.setTitle("Knight Quest");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
