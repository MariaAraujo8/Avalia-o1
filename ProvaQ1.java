import java.util.Scanner;
public class ProvaQ1 {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Digite 1 nota");
    double nota1 = scanner.nextDouble();;

    System.out.println("Digite 2 nota");
    double nota2 = scanner.nextDouble();

     System.out.println("Digite 3 nota");
    double nota3 = scanner.nextDouble();

     System.out.println("Digite 4 nota");
    double nota4 = scanner.nextDouble();

     System.out.println("Digite 5 nota");
    double nota5 = scanner.nextDouble();

     System.out.println("Digite 6 nota");
    double nota6 = scanner.nextDouble();

     System.out.println("Digite 7 nota");
    double nota7 = scanner.nextDouble();

     System.out.println("Digite 8 nota");
    double nota8 = scanner.nextDouble();

    // calculando medias bimestrais
    double bimestre1 = (nota1 + nota2) /2;
    double bimestre2 = (nota3 + nota4) /2;
    double bimestre3 = (nota5 + nota6) /2;
    double bimestre4 = (nota7 + nota8) /2;

    // calculando medias semestrais
    double mediaSemestre1 = (bimestre1 + bimestre2) /2;
    double mediaSemestre2 = (bimestre1 + bimestre2) /2;

    // Media final
    double mediaFinal = (mediaSemestre1 + mediaSemestre2) /2;

    // Exibindo resultados
    System.out.println("\nPráticas\n");
    System.out.printf("1º Bimestre: %.1f\n", bimestre1);
    System.out.printf("2º Bimestre: %.1f\n", bimestre1);
    System.out.printf("1º Semestre: %.1f\n", mediaSemestre1);
    System.out.println("-----------------------");
    System.out.printf("3º Bimestre: %.1f\n", bimestre3);
    System.out.printf("4º Bimestre: %.1f\n", bimestre4);
    System.out.printf("1º Semestre: %.1f\n", mediaSemestre2);
    System.out.println("-----------------------");
    System.out.printf("Média Final: %.1f\n", mediaFinal);

    scanner.close();

  } 
}