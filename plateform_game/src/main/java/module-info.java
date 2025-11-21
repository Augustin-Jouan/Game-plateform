module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;
    requires javafx.base;

    opens com.example to javafx.fxml;
    exports com.example;
    exports com.example.Block;
    opens com.example.Block to javafx.fxml;
    exports com.example.Movement;
    opens com.example.Movement to javafx.fxml;
    exports com.example.Entity;
    opens com.example.Entity to javafx.fxml;
    exports com.example.Input;
    opens com.example.Input to javafx.fxml;
    exports com.example.Pane;
    opens com.example.Pane to javafx.fxml;
    exports com.example.SpriteManager;
    opens com.example.SpriteManager to javafx.fxml;
    exports com.example.Graphics;
    opens com.example.Graphics to javafx.fxml;
}
