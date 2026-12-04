package fr.esir.omd.ci;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Point d'entrée principal de l'application JavaFX de gestion de tâches.
 */
public class App extends Application {

  /**
   * Lance l'application JavaFX.
   *
   * @param args les arguments de la ligne de commande
   */
  public static void main(String[] args) {
    launch(args);
  }

  /**
   * Initialise et affiche la fenêtre principale à partir de la vue FXML.
   *
   * @param primaryStage la fenêtre principale JavaFX
   * @throws Exception en cas d'erreur de chargement du fichier FXML
   */
  @Override
  public void start(Stage primaryStage) throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/esir/omd/ci/TaskView.fxml"));
    primaryStage.setTitle("Liste de Tâches");
    primaryStage.setScene(new Scene(loader.load()));
    primaryStage.show();
  }
}
