package Ex04;

public class Prova {

    private static final int QUANTIDADE = 15; 
    private char[] questoesAluno = new char[QUANTIDADE];
    private Gabarito gabarito;
    private int acertos;
    private double nota;
    private int questaoAtual;

    public Prova(Gabarito gabarito) {
        this.setGabarito(gabarito);
        this.questaoAtual = 0; 
    }

    public boolean respostaAluno(char questao) {
        if (this.questaoAtual >= QUANTIDADE) {
            return false;
        }

        this.questoesAluno[this.questaoAtual] = questao;
        
        boolean acertou = (questao == this.gabarito.respostaQuestao(this.questaoAtual + 1));
        this.questaoAtual++;
        
        return acertou;
    }

    public int acertos() {
        this.acertos = 0;
        this.nota = 0.0;

        for (int i = 0; i < QUANTIDADE; i++) {
            
            if (this.questoesAluno[i] == this.gabarito.respostaQuestao(i + 1)) {
                this.acertos++;
                if (i < 10) {
                    this.nota += 0.5;
                } else {
                    this.nota += 1.0;
                }
            }
        }
        return this.acertos;
    }

    public double nota() {
        this.acertos();
        return this.nota;
    }

    public void setGabarito(Gabarito gabarito) {
        this.gabarito = gabarito;
    }

    public void setQuestoes(char[] questoesAluno) {
        this.questoesAluno = questoesAluno;
    }
}
