package Ex03;

import Ex02.Data;


public class vooFumantes extends voo {

    private int maxVagas;
    private int cadeirasFumantes;

    public vooFumantes(int numero, Data data, int maxVagas, int cadeirasFumantes) {

        super(numero, data, maxVagas);

        if (cadeirasFumantes < 0 || cadeirasFumantes > maxVagas) {
            throw new IllegalArgumentException("Quantidade de cadeiras para fumantes inválida");
        }

        this.maxVagas = maxVagas;
        this.cadeirasFumantes = cadeirasFumantes;
    }

    public int maxVagas() {
        return maxVagas;
    }

    public int cadeirasFumantes() {
        return cadeirasFumantes;
    }

    public char tipo(int cadeira) {

        if (cadeira < 1 || cadeira > maxVagas) {
            return '\0';
        }

        if (cadeira > maxVagas - cadeirasFumantes) {
            return 'F';
        }

        return 'N';
    }
}
