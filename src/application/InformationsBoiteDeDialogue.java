package application;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

class InformationsBoiteDeDialogue {
	@FXML private Label _test123;
	@FXML private void initialize() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(Main.fxmlPath + "barreOutils.fxml"));
            HBox barreOutils = loader.load();

            _test123.setText("TEST");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
