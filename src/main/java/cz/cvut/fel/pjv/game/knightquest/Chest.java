package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.text.Font;
import java.util.List;


public class Chest extends Item{
    private final Image chest = new Image("chest.png");
    private final Image chestOpened = new Image("chest_opened.png");
    private final Font myFont = Font.loadFont(getClass().getResourceAsStream("/yoster.ttf"), 13);
    private int currentCharIndex = 0;
    private long lastCharTime = 0;
    private boolean opened = false;
    private final List<Item> containedItems;
    private final boolean requiresKey;

    public Chest(int spawnX, int spawnY, int sizeX, int sizeY, List<Item> containedItems, boolean requiresKey) {
        super(spawnX, spawnY, sizeX, sizeY);
        this.containedItems = containedItems;
        this.requiresKey = requiresKey;
    }

    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(chest,spawnX,spawnY,sizeX,sizeY);

    }

    public void showOpened(GraphicsContext gc) {
        gc.drawImage(chestOpened,spawnX,spawnY,sizeX,sizeY);
    }

    /*public void drawAnimatedMessage(GraphicsContext gc, long now) {
        String message = "You have found key in a chest!";
        if (currentCharIndex < message.length()) {
            if (now - lastCharTime > 30_000_000) {
                currentCharIndex++;
                lastCharTime = now;
            }
        }

        gc.setFill(Color.WHITE);
        gc.setFont(myFont);
        String partial = message.substring(0, currentCharIndex);
        String[] lines = partial.split("\n");
        for (int i = 0; i < lines.length; i++) {
            gc.fillText(lines[i], 170, 390 + i * 20);
        }


    }*/

    public void update(GraphicsContext gc, Knight knight, Inventory inventory) {
        if (opened || (knight.isCloseTo(this, KeyCode.E) &&
                (!requiresKey || inventory.containsItem(Key.class)))) {
            showOpened(gc);

            if (!opened && containedItems != null) {
                for (Item item : containedItems) {
                    inventory.add(item);
                }
            }

            opened = true;

        } else {
            show(gc, spawnX, spawnY, sizeX, sizeY);
        }
    }

}
