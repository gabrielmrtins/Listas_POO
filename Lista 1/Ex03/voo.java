package Ex03;

import Ex02.Data;


public class voo {

    private int numero;
    private Data data;
    private boolean[] ocupadas;

    
    public voo(int numero, Data data) {
        this(numero, data, 100);
    }

    
    public voo(int numero, Data data, int maxVagas) {
        if (maxVagas <= 0) {
            throw new IllegalArgumentException("Capacidade inválida");
        }

        this.numero = numero;
        this.data = data.clone();
        this.ocupadas = new boolean[maxVagas];
    }

    public int proximoLivre() {
        for (int i = 0; i < ocupadas.length; i++) {
            if (!ocupadas[i]) {
                return i + 1;
            }
        }
        return 0;
    }

    public boolean verifica(int cadeira) {
        if (cadeira < 1 || cadeira > ocupadas.length) {
            return false;
        }
        return ocupadas[cadeira - 1];
    }

    public boolean ocupa(int cadeira) {
        if (cadeira < 1 || cadeira > ocupadas.length || ocupadas[cadeira - 1]) {
            return false;
        }

        ocupadas[cadeira - 1] = true;
        return true;
    }

    public int vagas() {
        int livres = 0;

        for (boolean o : ocupadas) {
            if (!o) {
                livres++;
            }
        }

        return livres;
    }

    public int getVoo() {
        return numero;
    }

    public Data getData() {
        return data.clone();
    }
}
