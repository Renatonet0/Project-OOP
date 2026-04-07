package hva.core;

public class Verao implements Estacao {

    @Override
    public EstacaoArvore getEstacaoCaduca() {
        return new VeraoCaduca();
    }

    @Override
    public EstacaoArvore getEstacaoPerene() {
        return new VeraoPerene();
    }

    @Override
    public Estacao getNext() {
        return new Outono();
    }

    @Override
    public String estacaoAtual() {
        return "1";
    }
}

