package hva.core;

import java.io.*;
import java.util.*;

public class Animais implements Serializable {

    private String _idAnimal;
    private String _nomeAnimal;
    private Especies _especie;
    private int _influenciaHabitat;
    private Habitats _habitat;
    private List<Registo> _registo;
    private List<String> _historicoVac;

    public Animais(String idAnimal, String nomeAnimal, Especies especie, Habitats habitat) {
        _idAnimal = idAnimal;
        _nomeAnimal = nomeAnimal;
        _especie = especie;
        _habitat = habitat;
        _influenciaHabitat = 0;
        _registo = new ArrayList<Registo>();
        _historicoVac = new ArrayList<String>();
    }

    public String getIdAnimal() {
        return _idAnimal;
    }

    public String getNomeAnimal() {
        return _nomeAnimal;
    }

    public String getIdHabitat() {
        return _habitat.getIdHabitat();
    }

    public String getIdEspecie() {
        return _especie.getIdEspecie();
    }

    public int getInfluenciaHabitat() {
        return _influenciaHabitat;
    }

    public void setInfluenciaHabitat(int influenciaHabitat) {
        _influenciaHabitat = influenciaHabitat;
    }

    public void addRegisto(Registo reg) {
        _registo.add(reg);
    }

    public double calculaSatisfacao() {
        return _habitat.calculaSatisfacaoAnimal(this.getIdEspecie()) + _influenciaHabitat;
    }

    public void addHistorico(int dano, boolean WrongVac) {
        if (!WrongVac) {
            _historicoVac.add("NORMAL");
        } else if (WrongVac && dano == 0) {
            _historicoVac.add("CONFUSÃO");
        } else if (1<=dano && dano<=4) {
            _historicoVac.add("ACIDENTE");
        } else if (dano>=5) {
            _historicoVac.add("ERRO");
        }
    }

    public List<String> getRegisto() {
        List<String> info = new ArrayList<>();

        for (Registo reg: _registo) {
            info.add(reg.toString());
        }
        return info;
    }

    public String getHistorialSaude() {
        int size = _historicoVac.size();
        if (size>0) {
            String historico = "";
            int count = 0;
            for (String s : _historicoVac) {
                historico += s;
                if (++count < size) {
                    historico += ",";
                }
            return historico;
            }
        }
        return "VOID";
    }

    public String toString() {
        return ("ANIMAL|" + _idAnimal + "|" + _nomeAnimal + "|" + _especie.getIdEspecie() + "|" + this.getHistorialSaude() + "|" + _habitat.getIdHabitat());
    }

    public void setHabitat(Habitats habitat) {
        _habitat = habitat;
    }
}

