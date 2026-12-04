package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * Gère la collection de tâches en mémoire.
 */
public class TaskManager {

  private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);
  private final List<Task> tasks;

  /**
   * Initialise un gestionnaire contenant une liste vide de tâches.
   */
  public TaskManager() {
    tasks = new ArrayList<>();
  }

  /**
   * Ajoute une nouvelle tâche à la liste.
   *
   * @param task la tâche à ajouter
   */
  public void addTask(Task task) {
    tasks.add(task);
    logger.info("Nouvelle tâche ajoutée {}", task.getTitle());
  }

  /**
   * Retourne la liste de toutes les tâches enregistrées.
   *
   * @return la liste des tâches
   */
  public List<Task> getTasks() {
    logger.debug("Récupération de la liste des {} tâches", tasks.size());
    return tasks;
  }

  /**
   * Méthode volontairement inutilisée afin de tester la détection de code mort par PMD.
   */
  private void codeMortPourPmd() {
    int variableInutilisee = 42;
  }
}
