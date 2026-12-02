package Ex02;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (isDataValida(dia, mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        } else {
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
    }

    private boolean isDataValida(int dia, int mes, int ano) {
        if (ano < 1 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }

        int[] diasPorMes = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (isAnoBissexto(ano)) {
            diasPorMes[2] = 29;
        }

        return dia <= diasPorMes[mes];
    }

    private boolean isAnoBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0);
    }

    public int compara(Data outraData) {
        if (this.ano > outraData.getAno()) return 1;
        if (this.ano < outraData.getAno()) return -1;

        if (this.mes > outraData.getMes()) return 1;
        if (this.mes < outraData.getMes()) return -1;

        if (this.dia > outraData.getDia()) return 1;
        if (this.dia < outraData.getDia()) return -1;

        return 0;
    }

    public int getDia() {
        return this.dia;
    }

    public int getMes() {
        return this.mes;
    }

    public String getMesExtenso() {
        String[] meses = {
            "", "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };
        return meses[this.mes];
    }

    public int getAno() {
        return this.ano ;
    }

    public boolean isBissexto() {
        return isAnoBissexto(this.ano);
    }

    @Override
    public Data clone() {
        return new Data(this.dia, this.mes, this.ano);
    }
}