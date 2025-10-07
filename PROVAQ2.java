import java.util.Scanner;

public class PROVAQ2 {

    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita a temperatura em Celsius
        System.out.println("--- Conversor de Temperatura ---");
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        
        // Lê a temperatura e a armazena em uma variável double
        double celsius = scanner.nextDouble();

        // Converte a temperatura para Fahrenheit usando a fórmula
        double fahrenheit = (celsius * 9/5) + 32;

        // Converte a temperatura para Kelvin usando a fórmula
        double kelvin = celsius + 273.15;

        // Exibe os resultados na tela de forma clara e organizada
        System.out.println("\n--- Resultados da Conversão ---");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        // Fecha o objeto Scanner para liberar recursos
        scanner.close();
    }
}