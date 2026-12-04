package fr.esir.omd.ci;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

/**
 * Gère l'exportation d'une liste de tâches aux formats JSON, CSV et PDF.
 */
public class FileHandler {

  /**
   * Enregistre la liste des tâches au format JSON.
   *
   * @param tasks la liste des tâches à exporter
   * @param filePath le chemin du fichier JSON de destination
   * @throws IOException en cas d'erreur d'écriture sur le disque
   */
  public void saveAsJson(List<Task> tasks, String filePath) throws IOException {
    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    try (FileWriter writer = new FileWriter(filePath)) {
      gson.toJson(tasks, writer);
    }
  }

  /**
   * Enregistre la liste des tâches au format CSV.
   *
   * @param tasks la liste des tâches à exporter
   * @param filePath le chemin du fichier CSV de destination
   * @throws IOException en cas d'erreur d'écriture sur le disque
   */
  public void saveAsCsv(List<Task> tasks, String filePath) throws IOException {
    CSVFormat format =
        CSVFormat.DEFAULT.builder().setHeader("Title", "Description", "Completed").build();
    try (CSVPrinter printer = new CSVPrinter(new FileWriter(filePath), format)) {
      for (Task task : tasks) {
        printer.printRecord(task.getTitle(), task.getDescription(), task.isCompleted());
      }
    }
  }

  /**
   * Génère un document PDF contenant la liste des tâches.
   *
   * @param tasks la liste des tâches à inclure
   * @param filePath le chemin du fichier PDF de destination
   * @throws DocumentException en cas d'erreur de création du document PDF
   * @throws IOException en cas d'erreur d'écriture sur le disque
   */
  public void generatePdf(List<Task> tasks, String filePath)
      throws DocumentException, IOException {
    Document document = new Document();
    PdfWriter.getInstance(document, new FileOutputStream(filePath));
    document.open();
    for (Task task : tasks) {
      document.add(new Paragraph("Title: " + task.getTitle()));
      document.add(new Paragraph("Description: " + task.getDescription()));
      document.add(new Paragraph("Completed: " + task.isCompleted()));
      document.add(new Paragraph("\n"));
    }
    document.close();
  }
}
