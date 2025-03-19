package cz.cvut.fel.pjv.game.knightquest;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;


import java.io.IOException;

public class KnightQuest extends Application {
    private final Image backgroundImage = new Image("menu.png");
    private final Image exitImage = new Image("exit.png");
    private final Font myFont = Font.loadFont(getClass().getResourceAsStream("/Heraldic Shadows.otf"), 80);
    private final double windowHeight = 600;
    private final double windowWidth = 700;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);

    @Override
    public void start(Stage stage) throws IOException {
        // set the initial window with background image
        GraphicsContext window = canvas.getGraphicsContext2D();
        window.drawImage(backgroundImage, 0, 0, windowWidth, windowHeight);
        // set the text and its colors and custom font
        GraphicsContext text = canvas.getGraphicsContext2D();
        text.setFill(Color.web("#003366"));
        text.setFont(myFont);
        text.fillText("Knights Quest", 150, 150);

        Knight knight = new Knight(-30,300,300,300,"menu.png");
        knight.spawn(window);

        Princess princess = new Princess(170,390);
        princess.spawn(window);

        // Create and exit button
        ImageView exit = new ImageView(exitImage);
        exit.setFitHeight(30);
        exit.setFitWidth(30);
         Button exitButton = new Button();
         exitButton.setGraphic(exit);
        exitButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        exitButton.setTranslateX(330);
        exitButton.setTranslateY(-270);
        exitButton.setOnAction(e -> stage.close());

        Button level1 = new Button("Level 1");
        level1.setStyle(
                "-fx-background-color: #71B3B7; " +
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +  // rounded the edges
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"

        );
        level1.setTranslateX(0);
        level1.setTranslateY(-100);
        level1.setOpacity(0.6);
        addHover(level1);
        level1.setOnAction(e -> new Level1().start(stage) );

        Button level2 = new Button("Level 2");
        level2.setStyle(
                "-fx-background-color: #71B3B7; " +
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +  // rounded the edges
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"

        );
        level2.setTranslateX(0);
        level2.setTranslateY(-40);
        level2.setOpacity(0.6);
        addHover(level2);
        level2.setOnAction(e -> new Level2().start(stage) );

        StackPane root = new StackPane(canvas,level1,level2,exitButton);
        Scene scene = new Scene(root, windowWidth, windowHeight);

        stage.setTitle("Knight Quest");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void addHover(Button button) {
        button.setOnMouseEntered(e -> button.setStyle(
                "-fx-background-color: #4A8A8F; " + // Darker blue while hover
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"
        ));

        button.setOnMouseExited(e -> button.setStyle(
                "-fx-background-color: #71B3B7; " + // Original blue
                        "-fx-border-color: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-width: 2px; " +
                        "-fx-border-radius: 20px; " +
                        "-fx-background-radius: 20px; " +
                        "-fx-text-fill: white; " +
                        "-fx-font-family: 'Times New Roman'; " +
                        "-fx-font-size: 20px; " +
                        "-fx-padding: 10px 10px;"
        ));
    }

    public static void main(String[] args) {
        launch();
    }



}
