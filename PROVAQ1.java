import java.util.Scanner;

public class PROVAQ1 {

    public static void main(String[] args) {
        // Cria um objeto Scanner para ler a entrada do usuário através do console.
        Scanner scanner = new Scanner(System.in);

        // Declaração das variáveis para armazenar as 8 notas do aluno.
        // A solicitação pede para usar `int`, então vamos considerar que as notas
        // são números inteiros (sem casas decimais).
        int nota1, nota2, nota3, nota4, nota5, nota6, nota7, nota8;

        // Exibe uma mensagem inicial para orientar o usuário.
        System.out.println("--- Sistema de Cálculo de Médias Escolares ---");
        System.out.println("Por favor, insira as 8 notas anuais do aluno (apenas números inteiros):");

        // Solicita e lê cada nota individualmente.
        System.out.print("Nota 1: ");
        nota1 = scanner.nextInt();
        System.out.print("Nota 2: ");
        nota2 = scanner.nextInt();
        System.out.print("Nota 3: ");
        nota3 = scanner.nextInt();
        System.out.print("Nota 4: ");
        nota4 = scanner.nextInt();
        System.out.print("Nota 5: ");
        nota5 = scanner.nextInt();
        System.out.print("Nota 6: ");
        nota6 = scanner.nextInt();
        System.out.print("Nota 7: ");
        nota7 = scanner.nextInt();
        System.out.print("Nota 8: ");
        nota8 = scanner.nextInt();

        // Calcula as médias bimestrais.
        // É importante converter para `double` na divisão para garantir que o resultado tenha casas decimais.
        double mediaBimestre1 = (double) (nota1 + nota2) / 2;
        double mediaBimestre2 = (double) (nota3 + nota4) / 2;
        double mediaBimestre3 = (double) (nota5 + nota6) / 2;
        double mediaBimestre4 = (double) (nota7 + nota8) / 2;

        // Calcula as médias semestrais.
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

        // Calcula a média final.
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibe todos os resultados formatados para uma casa decimal.
        System.out.println("\n--- Resultados ---");
        System.out.printf("1º Bimestre: %.1f\n", mediaBimestre1);
        System.out.printf("2º Bimestre: %.1f\n", mediaBimestre2);
        System.out.printf("1º Semestre: %.1f\n", mediaSemestre1);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f\n", mediaBimestre3);
        System.out.printf("4º Bimestre: %.1f\n", mediaBimestre4);
        System.out.printf("2º Semestre: %.1f\n", mediaSemestre2);
        System.out.println("----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);

        // Fecha o objeto Scanner para evitar vazamento de recursos.
        scanner.close();
    }
}