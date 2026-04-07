package hva.core;

public class ArvorePerene extends Arvores {

    public ArvorePerene(String idArvore, String nome, int idade, int dbLimpeza, EstacaoArvore estacaoAtual) {
        super(idArvore, nome, idade, dbLimpeza, estacaoAtual);
    }


    public String toString() {
        return ("ÁRVORE" + "|" + super.getIdArvore() + "|" + super.getNome() + "|" + super.getIdade() + "|" + super.getDificuldadeBaseLimpeza() + "|" + "PERENE" + "|" + super.getCicloBio());
    }
    
}
