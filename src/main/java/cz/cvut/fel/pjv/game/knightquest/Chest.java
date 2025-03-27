package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Chest extends Item{
    private final Image chest = new Image("chest.png");
    private final Image chestOpened = new Image("chest_opened.png");
    private final Font myFont = Font.loadFont(getClass().getResourceAsStream("/Heraldic Shadows.otf"), 13);

    public Chest(int spawnX, int spawnY, int sizeX, int sizeY) {
        super(spawnX, spawnY, sizeX, sizeY);
    }

    @Override
    public void show(GraphicsContext gc) {
        gc.drawImage(chest,spawnX,spawnY,sizeX,sizeY);

    }

    public void showOpened(GraphicsContext gc) {
        gc.drawImage(chestOpened,spawnX,spawnY,sizeX,sizeY);
    }

    /*public void showOpenMessage(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.setFont(myFont);
        gc.fillText("You have found key in a chest!\nMaybe you will need it for the second chest.", 200, 390);

    }*/


}
