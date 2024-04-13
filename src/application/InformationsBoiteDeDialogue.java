package application;

import java.awt.Desktop;
import java.net.URI;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;

public class InformationsBoiteDeDialogue {
	@FXML private void hyperlinkClicked(ActionEvent ev) {
		String hId = ((Hyperlink)ev.getSource()).getId();
		try {
			if(hId.equals("_faqHyperlink"))
				Desktop.getDesktop().browse(new URI("https://bit.ly/3PNqDba"));
			else if(hId.equals("_phoneHyperlink"))
				Desktop.getDesktop().browse(new URI("https://bit.ly/4azyVf4"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
