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
import java.util.logging.Logger;
import java.io.IOException;
import javafx.scene.control.Tooltip;

public class KnightQuest extends Application {
    private final Image backgroundImage = new Image("menu.png");
    private final Image exitImage = new Image("exit.png");
    private final Font myFont = Font.loadFont(getClass().getResourceAsStream("/Heraldic Shadows.otf"), 80);
    private final double windowHeight = 600;
    private final double windowWidth = 700;
    private final Canvas canvas = new Canvas(windowWidth, windowHeight);
    private final Logger logger = Logger.getLogger("KnightQuest Menu");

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

        Knight knight = new Knight(50,395,95,110,"menu.png",1);
        knight.spawn(window);

        Princess princess = new Princess(170,390, 80, 120);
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
        exitButton.setOnAction(e -> {
            logger.info("Exit button clicked. Closing application");
            stage.close();
        });

        // Create Level1 button and its appearance
        Button level1 = new Button("Level 1");
        Tools.addAppearnce(level1);
        level1.setTranslateX(0);
        level1.setTranslateY(-100);
        level1.setOpacity(0.6);
        Tools.addHover(level1);
        level1.setOnAction(e ->{
            logger.info("Level 1 button clicked. Starting Level 1...");
            new Level1().start(stage);
        });

        // Načteme postup hry
        GameProgress progress = GameProgress.loadProgress();

        // Create Level2 button and its appearance
        Button level2 = new Button("Level 2");
        Tools.addAppearnce(level2);
        level2.setTranslateX(0);
        level2.setTranslateY(-40);
        
        if (!progress.isLevel1Completed()) {
            level2.setDisable(true);  // Zakážeme tlačítko
            level2.setOpacity(0.3);   // Vizuálně znázorníme že je nedostupné
            
            // Přidáme tooltip s informací
            Tooltip tooltip = new Tooltip("Complete Level 1 first!");
            level2.setTooltip(tooltip);
        } else {
            level2.setOpacity(0.6);
            Tools.addHover(level2);
        }

        level2.setOnAction(e -> {
            logger.info("Level 2 button clicked. Starting Level 2...");
            new Level2().start(stage);
        });

        StackPane root = new StackPane(canvas,level1,level2,exitButton);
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
