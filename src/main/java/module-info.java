module cz.cvut.fel.pjv.game.knightquest {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.logging;
    requires javafx.swing;

    opens cz.cvut.fel.pjv.game.knightquest to javafx.fxml;
    exports cz.cvut.fel.pjv.game.knightquest;
}