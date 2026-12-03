package Ex05;

public class Vetor {

    int size;
    String [] vetor = new String[size]; 

    public Vetor(int size){

        this.setVetor(size);
        this.size = size;
    }

    public  setVetor(int size){

        String [] vetor = new String [size];

        for (int i = 0; i < vetor.length; i++) {
             vetor[i] = this.vetor[i];
        }

        return vetor;

    }

    public String getString(int posi){

        if(posi < 0 || posi < this.vetor.length){
            if(this.vetor[posi] == null  ){
                return null;
            }
        }
        return this.vetor[posi];
    }
}