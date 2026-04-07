package hva.core;
import java.io.Serializable;
import java.util.*;


public class Vacinas implements Serializable {
    private String _idVacina;
    private String _nomeVacina;
    private int _numeroAplicacoes;
    private List<String> _especies;
    
    public Vacinas(String idVacina, String nomeVacina, List<String> especies) {
        _idVacina = idVacina;
        _nomeVacina = nomeVacina;
        _especies = especies;
    }

    public String getIdVacina() {
        return _idVacina;
    }

    public String getNomeVacina() {
        return _nomeVacina;
    }

    public List<String> getEspeciesVacina() {
        return _especies;
    }

    public int getNumeroAplicacoes() {
        return _numeroAplicacoes;
    }

    public String toString() {
        int size = _especies.size();
        if (size == 0) {
            return ("VACINA|" + _idVacina + "|" + _nomeVacina + "|" + _numeroAplicacoes);
        }
        String info = "";
        int count = 0;
        _especies.sort(new Ordena() {});
        for (String esp : _especies) {
            info += esp;
            if (++count < size) {
                info += ",";
            }
        }
        return ("VACINA|" + _idVacina + "|" + _nomeVacina + "|" + _numeroAplicacoes + "|" + info);
    }

    public void adicionaAplicaCao() {
        _numeroAplicacoes++;
    }
}

