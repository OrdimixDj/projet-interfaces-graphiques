package application;
	
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.text.Font;


public class Main extends Application {
	public static final String title = "Pierre Feuille Ciseaux";
    public static Stage primaryStage;
    public final static String fxmlPath = "/resources/fxml/";
    public static boolean darkMode = false;
    public static int nbVies = 10;
    public static double fontSize = 10;
    public static final double fontCoef = 1.4;
    public static boolean enPartie = false;

	@Override
	public void start(Stage primaryStage) {
		Main.primaryStage = primaryStage;
		try {
			modifyPrimaryStage(sceneCreate("introPage.fxml",
					IntroPage.class), title);
            primaryStage.setResizable(false);
            primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static <T> Scene sceneCreate(String fxmlFileName, Class<T> controllerClass) throws IOException
    {
        FXMLLoader fxmlLoader = null;
        try {
            fxmlLoader = new FXMLLoader(Main.class.getResource(fxmlPath + fxmlFileName));
            fxmlLoader.setController(controllerClass.getDeclaredConstructor().newInstance());
        } catch (Exception e) {
            System.err.println("Error during FXML load");
        }
        
        return new Scene(fxmlLoader.load());
    }

	public static void modifyPrimaryStage(Scene newScene, String window_title) {       
        primaryStage.setScene(newScene);
        primaryStage.setTitle(window_title);
        primaryStage.sizeToScene();
    }
	
	public static void main(String[] args) {
		launch(args);
	}
}
