package application;
	
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;


public class Main extends Application {
    public static Stage primaryStage;
    public final static String fxmlPath = "/resources/fxml/";
    public static boolean darkMode = false;

	@Override
	public void start(Stage primaryStage) {
		Main.primaryStage = primaryStage;
		try {
			modifyPrimaryStage(sceneCreate("introPage.fxml",
					IntroPage.class), "TEST");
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
