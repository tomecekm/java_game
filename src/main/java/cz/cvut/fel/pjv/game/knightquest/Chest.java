package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import java.util.List;
import java.util.logging.Logger;

/**
 * Represents an interactive chest in the game that can contain items.
 * Chests can be locked (requiring a key) or unlocked, and can hold multiple items
 * that are transferred to the player's inventory when opened.
 */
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

    /**
     * Renders the closed chest sprite on the screen.
     * @param gc GraphicsContext to draw on
     * @param spawnX X coordinate to draw at
     * @param spawnY Y coordinate to draw at
     * @param sizeX Width to draw
     * @param sizeY Height to draw
     */
    @Override
    public void show(GraphicsContext gc, int spawnX, int spawnY, int sizeX, int sizeY) {
        gc.drawImage(chest,spawnX,spawnY,sizeX,sizeY);

    }

    /**
     * Renders the opened chest sprite on the screen.
     * @param gc GraphicsContext to draw on
     */
    public void showOpened(GraphicsContext gc) {
        gc.drawImage(chestOpened,spawnX,spawnY,sizeX,sizeY);
    }


    /**
     * Updates the chest's state and handles player interaction.
     * If the player is close enough and presses 'E', the chest will open if:
     * - It's not locked, or
     * - The player has a key in their inventory (for locked chests)
     * When opened, all contained items are transferred to the player's inventory.
     *
     * @param gc GraphicsContext to draw on
     * @param knight The player character
     * @param inventory The player's inventory
     */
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

    /**
     * Checks if the chest has been opened.
     * @return true if the chest is opened, false otherwise
     */
    public boolean isOpened() {
        return opened;
    }
}
