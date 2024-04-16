package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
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
    private boolean darkMode = false;
    private double fontSize = 14;
    
    public boolean getDarkMode()
    {
    	return darkMode;
    }

    public double getFontSize()
    {
    	return fontSize;
    }
    
    public void setDarkMode(boolean darkMode)
    {
    	this.darkMode = darkMode;
    }

    public void setFontSize(double fontSize)
    {
    	this.fontSize = fontSize;
    }
    
    @FXML private void turnDarkMode() {    	
    	if(_modeSombreCheckBox.isSelected())
    	{
    		darkMode = true;
            Main.primaryStage.getScene().getStylesheets().add(getClass().getResource(Main.cssPath + "darkMode.css").toExternalForm());
    	}
    	else
    	{
            darkMode = false;
            Main.primaryStage.getScene().getStylesheets().clear();
    	}
    }
    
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
        fontSize = value*14/10;
        _testSizeLabel.setFont(new Font(fontSize));
    }
	
	@FXML private void changerNbVies(ActionEvent e) {
		Main.jeu.set_maxPointsGagnants(Integer.valueOf(((RadioButton)e.getSource()).getText()));
	}
	
	@FXML private void initialize() {
		_modeSombreCheckBox.setSelected(darkMode);
		_slider.setValue(fontSize*10/14);
		_testSizeLabel.setFont(new Font(fontSize));

		for (Node node : _radioButtonsHBox.getChildren()) {
            if(((RadioButton)node).getText().equals(String.valueOf(Main.jeu.get_maxPointsGagnants())))
            {
            	((RadioButton)node).setSelected(true);
            }
        }

	}
}
