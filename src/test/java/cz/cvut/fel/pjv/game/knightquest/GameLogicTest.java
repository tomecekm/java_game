package cz.cvut.fel.pjv.game.knightquest;

import javafx.embed.swing.JFXPanel;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class GameLogicTest {
    private Knight knight;
    private Orc orc;
    private Demon demon;
    private Inventory inventory;

    @BeforeAll
    public static void initJFX() {
        // Initialize the JavaFX platform
        new JFXPanel();
    }

    @BeforeEach
    void setUp() {
        knight = new Knight(100, 100, 40, 45, "mapLevel1.png", 1);
        orc = new Orc(200, 200, 53, 37);
        demon = new Demon(300, 300, 65, 50);
        inventory = new Inventory();
        knight.setInventory(inventory);
        knight.SetOrc(orc);
    }

    @Test
    @DisplayName("Test knight lives system")
    void testKnightLives() {
        int initialLives = knight.getLives();

        // Test taking damage
        knight.mocHurt();
        assertEquals(initialLives - 1, knight.getLives());
        
        // Test death condition
        while (knight.getLives() > 0) {
            knight.mocHurt();
        }
        assertEquals(0, knight.getLives());
    }

    @Test
    @DisplayName("Test inventory and bow crafting")
    void testInventorySystem() {
        Web web = new Web(0, 0, 30, 30);
        Stick stick = new Stick(0, 0, 30, 30);
        
        assertTrue(inventory.add(web));
        assertTrue(inventory.add(stick));
        
        // Make inventory visible before crafting
        inventory.toggle();

        // Test crafting
        inventory.handleClick(inventory.createButtonX + 5, inventory.createButtonY + 5);
        
        // Verify crafting results
        assertTrue(inventory.containsItem(Bow.class));
        assertFalse(inventory.containsItem(Web.class));
        assertFalse(inventory.containsItem(Stick.class));
    }

    @Test
    @DisplayName("Test demon behavior")
    void testDemonBehavior() {
        assertTrue(demon.isAlive());
        
        // Test demon taking damage
        demon.hitByArrow();
        demon.hitByArrow();
        
        assertFalse(demon.isAlive());
    }

    @Test
    @DisplayName("Test orc behavior")
    void testOrcBehavior() {
        assertTrue(orc.isAlive());
        double initialPosXDouble = orc.posXdouble;
        
        // Test orc movement multiple times to ensure position change
        for(int i = 0; i < 10; i++) {
            orc.move(100, 300, orc.posY);
        }
        
        // Position should change
        assertNotEquals(initialPosXDouble, orc.posXdouble);
        
        // Test orc death
        orc.setAlive(false);
        assertFalse(orc.isAlive());
    }

    @Test
    @DisplayName("Test knight shooting")
    void testKnightShooting() {
        // Add bow to inventory
        inventory.add(new Bow(0, 0, 30, 30));
        
        // Test shooting without bow
        inventory.removeFirst(Bow.class);
        knight.shoot();
        
        // Add bow and test shooting
        inventory.add(new Bow(0, 0, 30, 30));
        knight.shoot();
    }

    @Test
    @DisplayName("Test chest interaction")
    void testChestInteraction() {
        Chest chest = new Chest(105, 105, 30, 30, Arrays.asList(new Key(0, 0, 30, 30)), false);
        Key key = new Key(0, 0, 30, 30);
        
        // Test chest without key
        knight.setPosX(100);
        knight.setPosY(100);
        assertFalse(chest.isOpened());
        
        // Test chest with key
        inventory.add(key);
        assertTrue(inventory.containsItem(Key.class));
    }

    @Test
    @DisplayName("Test character collision")
    void testCharacterCollision() {
        // Test collision with enemy
        knight.setPosX(200);
        knight.setPosY(200);
        
        knight.handleCollision(orc);
        
        // After collision, knight should lose a life
        assertTrue(knight.getLives() < 4);
        
        // Test collision with dead enemy
        orc.setAlive(false);
        int currentLives = knight.getLives();
        knight.handleCollision(orc);
        assertEquals(currentLives, knight.getLives());
    }

    @Test
    @DisplayName("Test knight arrow killing orc")
    void testKnightArrowKillsOrc() {
        // Setup
        knight.SetOrc(orc);
        inventory.add(new Bow(0, 0, 30, 30));

        // Position knight and orc
        knight.setPosX(100);
        knight.setPosY(100);
        orc.setPosX(140);  // Place orc right in front of knight
        orc.setPosY(100);

        // Shoot arrow
        knight.shoot();

        // Check collision
        knight.handleArrowCollision(orc);

        // Verify orc is dead
        assertFalse(orc.isAlive());
    }
}
