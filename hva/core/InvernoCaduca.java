package hva.core;

public class InvernoCaduca implements EstacaoArvore {

    @Override
    public double calculaEsforcoLimpeza(Arvores arvore) {
        return 0;
    }

    @Override
    public EstacaoArvore getNext() {
        return new PrimaveraCaduca();
    }

    @Override
    public String getCicloBio() {
        return "SEMFOLHAS";
    }
}
