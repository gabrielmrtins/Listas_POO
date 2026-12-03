package Ex04;

public class Gabarito{

    private static final int QUANTIDADE = 15;
    private char [] respostas = new char[QUANTIDADE];

   public Gabarito(char [] respostasCorretas){

    this.setRespostas(respostasCorretas);

   }

   public char respostaQuestao(int numeroQuestao){

    return this.respostas[numeroQuestao -1];
   }

   public void setRespostas(char [] respostasCorretas){
        int i = 0;

        for(i = 0; i<QUANTIDADE;i++){
            this.respostas[i] = respostasCorretas[i];
        }
   }


}