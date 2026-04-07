package hva.core;

import java.io.Serializable;

public abstract class Arvores implements Serializable {
    private String _idArvore;
    private String _nomeArvore;
    private int _idade;
    private int _dbLimpeza;
    private EstacaoArvore _estacaoAtual;
    private double _esforcoLimpeza;

    public Arvores(String idArvore, String nome, int idade, int dbLimpeza, EstacaoArvore estacaoAtual) {
        _idArvore = idArvore;
        _nomeArvore = nome;
        _idade = idade * 4;
        _dbLimpeza = dbLimpeza;
        _estacaoAtual = estacaoAtual;
    }


    public void calculaEsforcoLimpeza() {
        _esforcoLimpeza = _estacaoAtual.calculaEsforcoLimpeza(this);
    }


    public double getEsforcoLimpeza() {
        return _esforcoLimpeza;
    }


    public void avancaEstacao() {
        _estacaoAtual = _estacaoAtual.getNext();
        this.aumentaIdade();
    }


    public String getCicloBio() {
        return _estacaoAtual.getCicloBio();
    }
      

    public String getIdArvore() {
        return _idArvore;
    }

    public String getNome() {
        return _nomeArvore;
    }

    public int getIdade() {
        return _idade/4 ;
    }

    public int getDificuldadeBaseLimpeza() {
        return _dbLimpeza;
    }

    public void aumentaIdade() {
        _idade++ ;
    } 

    public abstract String toString();
    
}
