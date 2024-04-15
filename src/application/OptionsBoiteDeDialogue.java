package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class OptionsBoiteDeDialogue {
	@FXML Slider _slider;
	@FXML CheckBox _modeSombreCheckBox;
	@FXML Label _testSizeLabel;
	@FXML HBox _radioButtonsHBox;
	
	@FXML private void testSliderValue() {
        double gap = _slider.getBlockIncrement();

        double value = _slider.getValue();
        if (value % gap > (double)gap/2)
        {
            value = value - (value % gap) + gap;
        }
        else
        {
            value = value - (value % gap);
        }
        _slider.setValue(value);
        _testSizeLabel.setFont(new Font(Main.fontSize*Main.fontCoef));
        Main.fontSize = value;
    }
	
	@FXML private void changerNbVies(ActionEvent e) {
		Main.nbVies = Integer.valueOf(((RadioButton)e.getSource()).getText());
	}
	
	@FXML private void initialize() {
		_modeSombreCheckBox.setSelected(Main.darkMode);
		_slider.setValue(Main.fontSize);
		_testSizeLabel.setFont(new Font(Main.fontSize*Main.fontCoef));

		for (Node node : _radioButtonsHBox.getChildren()) {
            if(((RadioButton)node).getText().equals(String.valueOf(Main.nbVies)))
            {
            	((RadioButton)node).setSelected(true);
            }
        }

	}
}
