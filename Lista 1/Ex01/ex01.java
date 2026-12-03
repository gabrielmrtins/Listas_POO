public class ex01 {

    public static void main(String[] args) {

        Disciplina poo = new Disciplina("Programacao Orientada a Objetos");
        Disciplina calculo = new Disciplina("Calculo");

        
        poo.criarAluno("Carlos", 101, 7.0f, 8.0f, 9.0f);
        poo.criarAluno("Mariana", 102, 3.5f, 4.0f, 5.0f);

        bd.criarAluno("Joao", 201, 6.0f, 5.5f, 7.0f);

        
        poo.listarAlunos();
        System.out.println();
        calculo.listarAlunos();
    }
}