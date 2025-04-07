package cz.cvut.fel.pjv.game.knightquest;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Inventory {
    private boolean visible = false;
    private final int slotCount = 3;
    private final int slotSize = 30;
    private final int padding = 5;
    private final int x = 200;
    private final int y = 550;

    private final Item[] slots = new Item[slotCount];

    public void toggle() {
        visible = !visible;
    }

    public void draw(GraphicsContext gc) {
        if (!visible) return;


        gc.setFill(Color.rgb(0, 0, 0, 0.5));
        gc.fillRect(x - padding, y - padding, (slotSize + padding) * slotCount, slotSize + 2 * padding);

        for (int i = 0; i < slotCount; i++) {
            gc.setFill(Color.GRAY);
            gc.fillRect(x + i * (slotSize + padding), y, slotSize, slotSize);
            gc.setStroke(Color.WHITE);
            gc.strokeRect(x + i * (slotSize + padding), y, slotSize, slotSize);

            if (slots[i] != null) {
                // vykresli ikonu itemu pomocí jeho metody show()
                slots[i].show(gc, x + i * (slotSize + padding), y, slotSize, slotSize);
            }
        }
    }

    // Přidání itemu do prvního volného slotu
    public boolean add(Item item) {
        for (int i = 0; i < slotCount; i++) {
            if (slots[i] == null) {
                slots[i] = item;
                return true;
            }
        }
        return false; // inventář je plný
    }

    public boolean isVisible() {
        return visible;
    }



}
