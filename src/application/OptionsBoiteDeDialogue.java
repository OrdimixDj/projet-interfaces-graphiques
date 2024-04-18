package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class OptionsBoiteDeDialogue {
	@FXML private BorderPane _root;
	@FXML private Slider _slider;
	@FXML private Rectangle _rectangle;
	@FXML private CheckBox _modeSombreCheckBox;
	@FXML private Label _testSizeLabel;
	@FXML private HBox _radioButtonsHBox;
	private final static String imagePath = "/resources/images/";
	private final static String cssPath = "/resources/css/";
	private Stage primaryStage;
	private GestionJeu jeu;
	private GestionOptions options;
	
	public OptionsBoiteDeDialogue(Stage primaryStage, GestionJeu jeu, GestionOptions options)
	{
		this.primaryStage = primaryStage;
		this.jeu = jeu;
		this.options = options;
	}
    
    @FXML private void turnDarkMode() {    	
    	if(_modeSombreCheckBox.isSelected())
    		options.setDarkMode(true);
    	else
    		options.setDarkMode(false);
		changerModeSombre(primaryStage.getScene());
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
		options.setFontSize(value*14/10);
        _testSizeLabel.setFont(new Font(options.getFontSize()));
    }
	
	@FXML private void changerNbVies(ActionEvent e) {
		jeu.set_maxPointsGagnants(Integer.valueOf(((RadioButton)e.getSource()).getText()));
	}
	
	public void changerModeSombre(Scene scene) {
		if(options.getDarkMode())
		{
    		scene	.getStylesheets().add(getClass()
    				.getResource(cssPath + "darkMode.css").toExternalForm());
    		
    		scene.getRoot().lookupAll(".imageview").forEach(node -> {
	        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
	        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
	        		nomDarkMode = nomDarkMode.substring(nomDarkMode.lastIndexOf("/") + 1)
	        						.split("\\.")[0] + "DarkMode.png";
	        		if (Main.class.getResource(imagePath + nomDarkMode) != null) {
		            	((ImageView)node).setImage(new Image(Main.class.getResource(
		            			imagePath + nomDarkMode).toString()));
	        		}
	            }
	        });
    		
    		_root.getScene()
    				.getStylesheets().add(getClass()
					.getResource(cssPath + "darkMode.css").toExternalForm());
		}
    	else
    	{
            scene.getStylesheets().clear();
		
			scene.getRoot().lookupAll(".imageview").forEach(node -> {
	        	if (node instanceof ImageView && ((ImageView)node).getImage() != null) {
	        		String nomDarkMode = (((ImageView)node).getImage().getUrl());
	        		
	        		if (nomDarkMode.contains("DarkMode.png")) {
	        			nomDarkMode = nomDarkMode.replace("DarkMode.png", ".png");
		            	((ImageView)node).setImage(new Image(nomDarkMode));
	        		}
	            }
	        });
    		//_rectangle.setStyle(null);
    		//_testSizeLabel.setStyle(null);
    		_root.getScene().getStylesheets().clear();
    	}
	}
	
	@FXML private void initialize() {
		_modeSombreCheckBox.setSelected(options.getDarkMode());
		_slider.setValue(options.getFontSize()*10/14);
		_testSizeLabel.setFont(new Font(options.getFontSize()));

		for (Node node : _radioButtonsHBox.getChildren()) {
            if(((RadioButton)node).getText().equals(String.valueOf(jeu.get_maxPointsGagnants())))
            {
            	((RadioButton)node).setSelected(true);
            }
        }

	}
}
