package hva.core;

public class ArvoreCaduca extends Arvores {

    public ArvoreCaduca(String idArvore, String nome, int idade, int dbLimpeza, EstacaoArvore estacaoAtual) {
        super(idArvore, nome, idade, dbLimpeza, estacaoAtual);
    
    }

    public String toString() {
        return ("ÁRVORE" + "|" + super.getIdArvore() + "|" + super.getNome() + "|" + super.getIdade() + "|" + super.getDificuldadeBaseLimpeza() + "|" + "CADUCA" + "|" + super.getCicloBio());
    }

    
}