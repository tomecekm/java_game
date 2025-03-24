package cz.cvut.fel.pjv.game.knightquest;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.Scene;
import java.util.HashSet;
import java.util.Set;

public class Orc extends Character{
    public final int sizeX;
    public final int sizeY;
    private int frameIndex = 0;
    private final Image[] walkFrames = {
            new Image("orcwalk1.png"),
            new Image("orcwalk2.png"),
            new Image("orcwalk3.png"),
            new Image("orcwalk4.png"),
            new Image("orcwalk5.png"),
            new Image("orcwalk6.png"),
            new Image("orcwalk7.png"),
            new Image("orcwalk8.png")
    };

    public Orc(int spawnX, int spawnY,int sizeX, int sizeY) {
        super(spawnX, spawnY);
        this.sizeX = sizeX;
        this.sizeY = sizeY;
    }

    @Override
    public void spawn(GraphicsContext gc) {
        gc.drawImage(walkFrames[frameIndex], spawnX, spawnY, sizeX, sizeY);
    }

}
