package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import java.util.List;
import java.util.logging.Logger;


public class Chest extends Item {
    private final Image chest = new Image("chest.png");
    private final Image chestOpened = new Image("chest_opened.png");
    protected boolean opened = false;
    private final List<Item> containedItems;
    private final boolean requiresKey;
    private static final Logger logger = Logger.getLogger("Chest");
    private boolean loggedOpen = false;  // flag to track if opening was logged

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


    public void update(GraphicsContext gc, Knight knight, Inventory inventory) {
        if (opened || (knight.isCloseTo(this, KeyCode.E) && (!requiresKey || inventory.containsItem(Key.class)))) {
            showOpened(gc);

            if (!opened && containedItems != null) {
                for (Item item : containedItems) {
                    inventory.add(item);
                }
            }

            if (!opened && !loggedOpen) {  // Log only on first opening
                logger.info("Chest opened at position: " + getPosX() + ", " + getPosY());
                loggedOpen = true;
            }

            opened = true;

        } else {
            show(gc, spawnX, spawnY, sizeX, sizeY);
            }
    }

    public boolean isOpened() {
        return opened;
    }
}
