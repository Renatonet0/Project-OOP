package hva.core;

public class PrimaveraPerene implements EstacaoArvore {

    @Override
    public double calculaEsforcoLimpeza(Arvores arvore) {
        return arvore.getDificuldadeBaseLimpeza() * Math.log(arvore.getIdade() + 1);
    }

    @Override
    public EstacaoArvore getNext() {
        return new VeraoPerene();
    }

    @Override
    public String getCicloBio() {
        return "GERARFOLHAS";
    }
}