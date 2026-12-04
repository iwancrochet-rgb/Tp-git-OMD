package fr.esir.omd.ci;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Contrôleur JavaFX gérant la saisie et l'exportation des tâches.
 */
public class TaskController {
  @FXML private TextField titleField;
  @FXML private TextArea descriptionField;
  @FXML private Button saveJsonButton;
  @FXML private Button saveCsvButton;
  @FXML private Button savePdfButton;

  private final TaskManager manager;
  private final FileHandler fileHandler;

  private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

  /**
   * Crée un contrôleur avec un gestionnaire de tâches et un gestionnaire de fichiers.
   */
  public TaskController() {
    manager = new TaskManager();
    fileHandler = new FileHandler();
  }

  /**
   * Initialise les actions associées aux boutons d'enregistrement de la vue FXML.
   */
  public void initialize() {
    saveJsonButton.setOnAction(e -> saveTask("json"));
    saveCsvButton.setOnAction(e -> saveTask("csv"));
    savePdfButton.setOnAction(e -> saveTask("pdf"));
  }

  /**
   * Enregistre la tâche saisie dans le format demandé.
   *
   * @param format le format d'exportation ({@code json}, {@code csv} ou {@code pdf})
   */
  private void saveTask(String format) {
    logger.trace("Appel de saveTask avec le format : {}", format);
    String title = titleField.getText();
    String description = descriptionField.getText();

    if (title.isEmpty() || description.isEmpty()) {
      logger.warn("Les champs Titre et Description doivent être remplis.");
      return;
    }

    Task task = new Task(title, description, false);
    manager.addTask(task);

    try {
      switch (format) {
        case "json":
          fileHandler.saveAsJson(manager.getTasks(), "tasks.json");
          break;
        case "csv":
          fileHandler.saveAsCsv(manager.getTasks(), "tasks.csv");
          break;
        case "pdf":
          fileHandler.generatePdf(manager.getTasks(), "tasks.pdf");
          break;
        default:
          System.out.println("Format non supporté : " + format);
      }
    } catch (Exception e) {
      logger.error(
          "Erreur lors de l'enregistrement de la tâche '{}' au format {}", title, format, e);
    }
  }
}
