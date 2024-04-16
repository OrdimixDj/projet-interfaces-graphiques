package application;
	
import java.io.IOException;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class Main extends Application {
	public static final String title = "Pierre Feuille Ciseaux";
    public static Stage primaryStage;
    public final static String fxmlPath = "/resources/fxml/";
    public final static String imagePath = "/resources/images/";
    public final static String cssPath = "/resources/css/";
    public static String actualFxml = "";
    public static boolean enPartie = false;
    public static GestionJeu jeu = new GestionJeu();
    public static OptionsBoiteDeDialogue options = new OptionsBoiteDeDialogue();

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
        
        actualFxml = fxmlFileName;
        return new Scene(fxmlLoader.load());
    }
	
	public static void ajouterBarreDoutils(BorderPane _root) {
		try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource(Main.fxmlPath + "barreOutils.fxml"));
            loader.setController(new BarreOutils());
            VBox barreOutils = loader.load();
            _root.setTop(barreOutils);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}

	public static void modifyPrimaryStage(Scene newScene, String window_title) {       
        Main.options.changerModeSombre(newScene);
        primaryStage.setScene(newScene);
        primaryStage.setTitle(window_title);
        primaryStage.sizeToScene();
    }
	
	public static void main(String[] args) {
		launch(args);
	}
}
