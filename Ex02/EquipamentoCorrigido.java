package Ex02;

public class EquipamentoCorrigido extends Equipamento{

    private int []mesCompra;
    private int mesCorrente;

    public EquipamentoCorrigido(int numeroDeEquipamentos){
        super(numeroDeEquipamentos);
        this.mesCompra = new int [numeroDeEquipamentos];  
        this.mesCorrente = 1;
    }

    public int getMesCompra(int numero){
        return this.mesCompra[numero];
    }

    public void setMesCompra(int numero, int mes){

        if(mes < 1 || mes >12){
            System.out.println("Nao sera possivel adicionar esse valor");
        }
        else{
            this.mesCompra[numero] = mes;
        }

    }

    public void corrige(int percentual){
        for(int i = 0; i<mesCompra.length; i++){
            if(this.mesCorrente == this.getMesCompra(i)){
                int valorCorrigido = (int) (this.getValor(i) + (this.getValor(i) * (percentual / 100.0)));

                this.setValor(i,valorCorrigido);

            }
        }
        if(this.mesCorrente == 12){
            this.mesCorrente = 1;
        }
        else{
             this.mesCorrente++;
        }
    }

    public void substitui (EquipamentoCorrigido outro){
        if (this.getNumeroEquipamentos() == outro.getNumeroEquipamentos()){

        for(int i = 0 ; i < this.mesCompra.length;i++){
            int valorOutro = outro.getValor(i);
            this.setValor(i,valorOutro);
            int mesOutro = outro.getMesCompra(i);
            this.setMesCompra(i, mesOutro); 
        }
    }
    }

}