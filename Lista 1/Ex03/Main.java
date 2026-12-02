package Ex03;

import java.util.Scanner;
import Ex02.Data;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Numero do voo: ");
        int numero = Integer.parseInt(entrada.nextLine().trim());

        System.out.print("Dia: ");
        int dia = Integer.parseInt(entrada.nextLine().trim());

        System.out.print("Mes: ");
        int mes = Integer.parseInt(entrada.nextLine().trim());

        System.out.print("Ano: ");
        int ano = Integer.parseInt(entrada.nextLine().trim());

        System.out.print("Capacidade do aviao: ");
        int maxVagas = Integer.parseInt(entrada.nextLine().trim());

        System.out.print("Cadeiras para fumantes: ");
        int fumantes = Integer.parseInt(entrada.nextLine().trim());

        Data data = new Data(dia, mes, ano);

        vooFumantes voo = new vooFumantes(numero, data, maxVagas, fumantes);

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\nMENU");
            System.out.println("1 - Consultar cadeira");
            System.out.println("2 - Ocupar cadeira");
            System.out.println("3 - Informacoes do voo");
            System.out.println("0 - Sair");

            System.out.print("Opcao: ");
            opcao = Integer.parseInt(entrada.nextLine().trim());

            if (opcao == 1) {

                System.out.println("Proxima cadeira livre: " + voo.proximoLivre());

                System.out.print("Digite uma cadeira para consultar: ");
                int cadeira = Integer.parseInt(entrada.nextLine().trim());

                if (cadeira >= 1 && cadeira <= voo.maxVagas()) {

                    System.out.println("Situacao: "
                            + (voo.verifica(cadeira) ? "Ocupada" : "Livre"));

                    System.out.println("Tipo: "
                            + (voo.tipo(cadeira) == 'F' ? "Fumante" : "Nao fumante"));

                } else {
                    System.out.println("Cadeira invalida.");
                }

            } else if (opcao == 2) {

                System.out.print("Digite a cadeira que deseja ocupar: ");
                int cadeira = Integer.parseInt(entrada.nextLine().trim());

                if (voo.ocupa(cadeira)) {
                    System.out.println("Cadeira ocupada com sucesso!");
                } else {
                    System.out.println("Nao foi possivel ocupar a cadeira.");
                }

            } else if (opcao == 3) {

                System.out.println("\nNumero do voo: " + voo.getVoo());
                System.out.println("Data: " + voo.getData().getDia() + "/"
                        + voo.getData().getMes() + "/"
                        + voo.getData().getAno());
                System.out.println("Capacidade: " + voo.maxVagas());
                System.out.println("Cadeiras para fumantes: " + voo.cadeirasFumantes());
                System.out.println("Cadeiras para nao fumantes: "
                        + (voo.maxVagas() - voo.cadeirasFumantes()));
                System.out.println("Vagas disponiveis: " + voo.vagas());

            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }

        System.out.println("Programa encerrado.");
        entrada.close();
    }
}
