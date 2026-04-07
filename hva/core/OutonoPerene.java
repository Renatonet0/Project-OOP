package hva.core;

public class OutonoPerene implements EstacaoArvore {

    @Override
    public double calculaEsforcoLimpeza(Arvores arvore) {
        return arvore.getDificuldadeBaseLimpeza() * Math.log(arvore.getIdade() + 1);
    }

    @Override
    public EstacaoArvore getNext() {
        return new InvernoPerene();
    }

    @Override
    public String getCicloBio() {
        return "COMFOLHAS";
    }
}
