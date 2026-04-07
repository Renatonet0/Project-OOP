package hva.core;

public class Primavera implements Estacao {
    
    @Override
    public EstacaoArvore getEstacaoCaduca() {
        return new PrimaveraCaduca();
    }

    @Override
    public EstacaoArvore getEstacaoPerene() {
        return new PrimaveraPerene();
    }

    @Override
    public Estacao getNext() {
        return new Verao();
    }

    @Override
    public String estacaoAtual() {
        return "0";
    }
}
