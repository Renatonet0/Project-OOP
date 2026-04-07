package hva.core;

public class InvernoPerene implements EstacaoArvore {

    @Override
    public double calculaEsforcoLimpeza(Arvores arvore) {
        return arvore.getDificuldadeBaseLimpeza() * 2 * Math.log(arvore.getIdade() + 1);
    }

    @Override
    public EstacaoArvore getNext() {
        return new PrimaveraPerene();
    }

    @Override
    public String getCicloBio() {
        return "LARGARFOLHAS";
    }
}
