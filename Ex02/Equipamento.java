package Ex02;

public class Equipamento{

    private int [] valor;

    public Equipamento (int numeroEquipamento){
        this.valor = new int[numeroEquipamento];
    }

    public void setValor (int numero, int valor){

        this.valor[numero] = valor;
    }

    public int getValor(int numero){

        return this.valor[numero];
    }

    public int getNumeroEquipamentos(){
        return valor.length;
    }
}