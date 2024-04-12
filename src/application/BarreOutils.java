package application;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class BarreOutils {
	@FXML private void boutonQuitter() {
		Platform.exit();
	}
	
	
	@FXML private void initialize() {
	}
}
