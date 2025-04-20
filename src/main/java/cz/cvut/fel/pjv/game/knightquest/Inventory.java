package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import javafx.scene.text.Font;
import java.util.logging.Logger;

/**
 * Represents the player's inventory system in the game.
 * Manages item storage, crafting mechanics, and visual representation of the inventory UI.
 * The inventory can be toggled visible/invisible and supports item crafting (e.g., creating a bow from web and stick).
 */
public class Inventory {
    private static final Logger logger = Logger.getLogger("Inventory");
    private boolean visible = false;
    private final int slotCount = 3;
    private final int slotSize = 30;
    private final int padding = 5;
    private final int x = 200;
    private final int y = 50;
    private final int createButtonW = 90;
    private final int createButtonH = 25;
    protected final int createButtonX = 200 + ((slotSize + padding) * slotCount - createButtonW) / 2;
    protected final int createButtonY = 10;

    private final Item[] slots = new Item[slotCount];

    public void toggle() {
        visible = !visible;
    }

    /**
     * Renders the inventory UI if visible.
     * Displays inventory slots, items, and the crafting button when appropriate materials are available.
     *
     * @param gc GraphicsContext to draw on
     */
    public void draw(GraphicsContext gc) {
        if (!visible) return;

        gc.setFill(Color.rgb(0, 0, 0, 0.5));
        gc.fillRect(x - padding, y - padding, (slotSize + padding) * slotCount, slotSize + 2 * padding);

        // Draw inventory slots and items
        for (int i = 0; i < slotCount; i++) {
            gc.setFill(Color.GRAY);
            gc.fillRect(x + i * (slotSize + padding), y, slotSize, slotSize);
            gc.setStroke(Color.WHITE);
            gc.strokeRect(x + i * (slotSize + padding), y, slotSize, slotSize);

            if (slots[i] != null) {
                // vykresli ikonu itemu pomocí jeho metody show()
                slots[i].show(gc, x + i * (slotSize + padding), y, slotSize, slotSize);
            }

            // Draw crafting button if materials are available
            if (containsItem(Web.class) && containsItem(Stick.class)) {
                gc.setFill(Color.web("#4CAF50")); // Green background
                gc.fillRoundRect(createButtonX, createButtonY, createButtonW, createButtonH, 10, 10);

                gc.setStroke(Color.web("#2E7D32")); // Dark border
                gc.setLineWidth(1.5);
                gc.strokeRoundRect(createButtonX, createButtonY, createButtonW, createButtonH, 10, 10);

                gc.setFill(Color.WHITE);
                gc.setFont(Font.font("Verdana", 12));
                gc.fillText("Create Bow", createButtonX + 10, createButtonY + 17);
            }
        }
    }

    /**
     * Adds an item to the first available inventory slot.
     *
     * @param item The item to add
     * @return true if the item was added successfully, false if inventory is full
     */
    public boolean add(Item item) {
        for (int i = 0; i < slotCount; i++) {
            if (slots[i] == null) {
                slots[i] = item;
                logger.info("Added " + item.getClass().getSimpleName() + " to inventory slot " + i);
                return true;
            }
        }
        return false; // inventory is full
    }

    /**
     * Checks if the inventory contains an item of the specified type.
     *
     * @param itemType The class type to check for
     * @return true if an item of the specified type exists in the inventory
     */
    public boolean containsItem(Class<?> itemType) {
        for (Item item : slots) {
            if (item != null && itemType.isAssignableFrom(item.getClass())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Removes the first occurrence of an item of the specified type from the inventory.
     *
     * @param itemType The class type of item to remove
     */
    public void removeFirst(Class<?> itemType) {
        for (int i = 0; i < slotCount; i++) {
            if (slots[i] != null && slots[i].getClass().equals(itemType)) {
                logger.info("Removed " + itemType.getSimpleName() + " from inventory slot " + i);
                slots[i] = null;
                return;
            }
        }
    }

    /**
     * Manages crafting mechanics when the crafting button is clicked and required materials are available.
     *
     * @param mouseX X coordinate of the mouse click
     * @param mouseY Y coordinate of the mouse click
     */
    public void handleClick(double mouseX, double mouseY) {
        if (visible &&
                mouseX >= createButtonX && mouseX <= createButtonX + createButtonW &&
                mouseY >= createButtonY && mouseY <= createButtonY + createButtonH &&
                containsItem(Web.class) && containsItem(Stick.class)) {

            removeFirst(Web.class);
            removeFirst(Stick.class);
            add(new Bow(0, 0, 30, 30));
            logger.info("Successfully crafted bow");
        }
    }





}
