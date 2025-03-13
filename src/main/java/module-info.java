module cz.cvut.fel.pjv.game.knightquest {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens cz.cvut.fel.pjv.game.knightquest to javafx.fxml;
    exports cz.cvut.fel.pjv.game.knightquest;
}