package fr.esir.omd;

import java.util.Scanner;

/**
 * Calculette simple prenant en charge les quatre opérations arithmétiques de base.
 */
public class Calculette {

  /**
   * Additionne deux nombres.
   *
   * @param b le premier opérande
   * @param a le second opérande
   * @return la somme de {@code a} et {@code b}
   */
  public double additionner(double b, double a) {
    return a + b;
  }

  /**
   * Soustrait le second nombre au premier.
   *
   * @param a le premier opérande
   * @param b le second opérande
   * @return la différence {@code a - b}
   */
  public double soustraire(double a, double b) {
    return a - b;
  }

  /**
   * Multiplie deux nombres.
   *
   * @param a le premier opérande
   * @param b le second opérande
   * @return le produit {@code a * b}
   */
  public double multiplication(double a, double b) {
    return a * b;
  }

  /**
   * Divise le premier nombre par le second.
   *
   * @param a le dividende
   * @param b le diviseur (doit être non nul)
   * @return le quotient {@code a / b}
   * @throws ArithmeticException si {@code b} vaut 0
   */
  public double divisionChangement(double a, double b) {
    if (b == 0) {
      throw new ArithmeticException("Impossible.");
    }
    return a / b;
  }

  /**
   * Exécute l'opération arithmétique indiquée par l'opérateur.
   *
   * @param a le premier opérande
   * @param b le second opérande
   * @param operateur l'opérateur ({@code +}, {@code -}, {@code *} ou {@code /})
   * @return le résultat du calcul
   * @throws IllegalArgumentException si l'opérateur n'est pas reconnu
   */
  public double calculer(double a, double b, char operateur) {
    return switch (operateur) {
      case '+' -> additionner(a, b);
      case '-' -> soustraire(a, b);
      case '*' -> multiplication(a, b);
      case '/' -> divisionChangement(a, b);
      default -> throw new IllegalArgumentException("Opérateur invalide : " + operateur);
    };
  }

  /**
   * Point d'entrée console de la calculette.
   *
   * @param args les arguments de la ligne de commande
   */
  public static void main(String[] args) {
    Calculette calculette = new Calculette();

    try (Scanner scanner = new Scanner(System.in)) {
      System.out.print("Premier nombre : ");
      double a = scanner.nextDouble();

      System.out.print("Opérateur (+, -, *, /) : ");
      char operateur = scanner.next().charAt(0);

      System.out.print("Deuxième nombre : ");
      double b = scanner.nextDouble();

      double resultat = calculette.calculer(a, b, operateur);
      System.out.println("Résultat : " + resultat);
    } catch (ArithmeticException | IllegalArgumentException e) {
      System.out.println("Erreur : " + e.getMessage());
    }
  }
}
