package hva.core;
import java.io.*;
import java.util.*;

public class Especies implements Serializable {

    private String _idEspecie;
    private String _nomeEspecie;
    private int _numeroVeterinarios;
    private HashMap<String, Animais> _animais;
    
    public Especies(String idEspecie, String nomeEspecie) {
        _animais = new HashMap<>();
        _numeroVeterinarios = 0;
        _idEspecie = idEspecie;
        _nomeEspecie = nomeEspecie;
    }

    public boolean contemAnimal(String idAnimal) {
        return _animais.containsKey(idAnimal.toLowerCase());
    }

    public String getNomeEspecie(){
        return _nomeEspecie;
    }

    public String getIdEspecie() {
        return _idEspecie;
    }

    public Animais getAnimal(String idAnimal) {
        return _animais.get(idAnimal.toLowerCase());
    }

    public double calculaSatisfacaoAnimais() {
        double res=0;
        for (Animais animal: _animais.values()) {
            res += animal.calculaSatisfacao();
        }
        return res;
    }

    public int getNumeroVeterinarios() {
        return _numeroVeterinarios;
    }

    public int getPopulacao() {
        return _animais.size();
    }

    public void adicionaVeterinario() {
        _numeroVeterinarios++;
    }

    public void removeVeterinario() {
        _numeroVeterinarios--;
    }

    public List<String> getInfoAnimais() {
        List<String> info = new ArrayList<>();
        for (Animais animal : _animais.values()) {
            info.add(animal.toString());
        }
        return info;
    }

    public void adicionarAnimal(Animais animal) {
        _animais.put(animal.getIdAnimal().toLowerCase(),animal);
    }

}

