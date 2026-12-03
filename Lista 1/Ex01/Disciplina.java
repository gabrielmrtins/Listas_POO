public class Disciplina {

    private int capacidadeMaxima = 30;
    private String nomeDisciplina;
    private aluno[] alunos = new aluno[capacidadeMaxima];
    private quantidadeDeAlunos = 0;
    
    public criarAluno(String nome, int matricula, float prova1, float prova2, float trabalho){
       
       if (quantidadeAlunos >= capacidadeMaxima) {
            System.out.println("Erro: A disciplina " + nomeDisciplina + " já atingiu 30 alunos.");
            return;
        }
        Aluno novo = new Aluno();
        novo.setNome(nome);
        novo.setMatricula(matricula);
        novo.setProva1(prova1);
        novo.setProva2(prova2);
        novo.setTrabalho(trabalho);

        alunos[quantidadeAlunos] = novo;
        quantidadeAlunos++; 
    }

    public Disciplina(String nomeDisciplina){
        this.nomeDisciplina = nomeDisciplina;
    }

    public void listarAlunos() {
        System.out.println("Disciplina: " + nomeDisciplina );
        for (int i = 0; i < quantidadeAlunos; i++) {
            Aluno a = alunos[i];
            float media = a.calcularMedia();
            float finalNec = a.calcularFinalNecessaria(media);

            System.out.printf("Matricula: %d | Nome: %s | Media: %.2f | Precisa na Final: %.2f%n",
                    a.getMatricula(), a.getNome(), media, finalNec);
        }
}
}