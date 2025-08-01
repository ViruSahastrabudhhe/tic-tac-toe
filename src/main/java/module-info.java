module org.personal.tictactoe {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.personal.tictactoe to javafx.fxml;
    opens org.personal.tictactoe.ui to javafx.fxml;
    opens org.personal.tictactoe.domain to javafx.fxml;
    opens org.personal.tictactoe.logic to javafx.fxml;
    exports org.personal.tictactoe;
    exports org.personal.tictactoe.ui;
    exports org.personal.tictactoe.domain;
    exports org.personal.tictactoe.logic;
}