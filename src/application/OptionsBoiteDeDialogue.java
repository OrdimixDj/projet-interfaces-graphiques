package application;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.text.Font;

public class OptionsBoiteDeDialogue {
	@FXML Slider _slider;
	@FXML Label _testSizeLabel;
	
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
	
	@FXML private void initialize() {
		_slider.setValue(Main.fontSize);
		_testSizeLabel.setFont(new Font(Main.fontSize*Main.fontCoef));
	}
}
