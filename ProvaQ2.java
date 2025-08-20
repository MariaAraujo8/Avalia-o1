import java.util.Scanner;
public class ProvaQ2 {
public static void main(String[] args) {
    // Cria um objeto Scaanner para ler a entrada do usúario
    Scanner scanner = new Scanner(System.in);

    // Pede a temperatura em Celsius
    System.out.print("Digite a temperatura em graus Celsius (°C): ");
    double celsius = scanner.nextDouble();

    // Converte Celsius para fahrenheit usando a fórmula
    double fahrenheit = (celsius * 9 / 5) + 32;

    // Converte Celsius para Kelvin usando a fórmula
    double Kelvin = celsius + 273.15;

    // Exibe os resultados na tela
    System.out.println("\n--- Resultados da Conversão---");
    System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
    System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
    System.out.printf("Temperatura em Kelvin: %.2f °K\n", Kelvin);

    // Fecha o scanner
    scanner.close();
}
}
