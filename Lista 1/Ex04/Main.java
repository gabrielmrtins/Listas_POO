package Ex04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        char[] respostasOficiais = {
            'A', 'B', 'C', 'D', 'E',
            'A', 'B', 'C', 'D', 'E',
            'A', 'B', 'C', 'D', 'E'
        };

        Gabarito gabarito = new Gabarito(respostasOficiais);
        Prova prova = new Prova(gabarito);

        System.out.println("=== SIMULADO DE PROVA (15 QUESTÕES) ===");
        System.out.println("Digite a alternativa (A, B, C, D ou E) para cada questão:\n");

        for (int i = 0; i < 15; i++) {
            System.out.print("Questão " + (i + 1) + ": ");
            char resposta = scanner.next().trim().toUpperCase().charAt(0);
            
            prova.respostaAluno(resposta);
        }

        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Total de acertos: " + prova.acertos() + " de 15");
        System.out.println("Nota final: " + prova.nota());

        scanner.close();
    }
}
