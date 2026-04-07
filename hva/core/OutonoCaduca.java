package hva.core;

public class OutonoCaduca implements EstacaoArvore {

    @Override
    public double calculaEsforcoLimpeza(Arvores arvore) {
        return arvore.getDificuldadeBaseLimpeza() * 5 * Math.log(arvore.getIdade() + 1);
    }

    @Override
    public EstacaoArvore getNext() {
        return new InvernoCaduca();
    }

    @Override
    public String getCicloBio() {
        return "LARGARFOLHAS";
    }
}
