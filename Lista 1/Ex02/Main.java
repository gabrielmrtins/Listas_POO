package Ex02;

import java.util.Scanner;

public class Main {

    public static void main (String [] args){

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite uma data");

        System.out.println("Dia:");
        int dia = Integer.parseInt(entrada.nextLine().trim());

        System.out.println("Mes:");
        int mes = Integer.parseInt(entrada.nextLine().trim());

        System.out.println("Ano:");
        int ano = Integer.parseInt(entrada.nextLine().trim());

       Data dataNova = new Data(dia, mes, ano);

       System.out.println(dataNova.getDia()+" de "+dataNova.getMesExtenso()+" de "+ dataNova.getAno());
       Data dataAtual = dataNova.clone();
       System.out.println(dataAtual.getDia()+" de "+dataAtual.getMesExtenso()+" de "+ dataAtual.getAno());

       if(dataNova.compara(dataAtual) != 0){
        System.out.println("São diferentes");
       }
       else{
        System.out.println("São iguais");
       }
        
    }
}