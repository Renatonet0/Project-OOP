package hva.core;

public class Outono implements Estacao {
   
    @Override
    public EstacaoArvore getEstacaoCaduca() {
        return new OutonoCaduca();
    }

    @Override
    public EstacaoArvore getEstacaoPerene() {
        return new OutonoPerene();
    }

    @Override
    public Estacao getNext() {
        return new Inverno(); 
    }

    @Override
    public String estacaoAtual() {
        return "2";
    }
}
