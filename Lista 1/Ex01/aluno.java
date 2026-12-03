public class aluno extends ex01{

    int matricula;
    String nome;
    float prova1, prova2, trabalho;


     public float calcularMedia(){

        return ((prova1+prova2)*2.5f +trabalho*2)/7;
    }
    public float calcularFinalNecessaria(float media){
        return ((media-5)>0)? 0.0f : 5.0f - media;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setMatricula(int matricula){
        this.matricula = matricula;
    }
    public void setProva1(float prova1){
        this.prova1 = prova1;
    }
    public  void setProva2(float prova2){
        this.prova2 = prova2;
    }
    public void setTrabalho(float trabalho){
        this.trabalho = trabalho;
    }

    public String getNome(){
        return nome;
    }
    public int getMatricula(){
        return matricula;
    }

    
}