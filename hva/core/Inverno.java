package hva.core;

public class Inverno implements Estacao {
    
    @Override
    public EstacaoArvore getEstacaoCaduca() {
        return new InvernoCaduca();
    }

    @Override
    public EstacaoArvore getEstacaoPerene() {
        return new InvernoPerene();
    }

    @Override
    public Estacao getNext() {
        return new Primavera();
    }

    @Override
    public String estacaoAtual() {
        return "3";
    }
}   