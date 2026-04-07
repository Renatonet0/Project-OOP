package hva.core;
import hva.core.exception.DuplicateTreeKeyExceptionCore;
import java.io.Serializable;
import java.util.*;

public class Habitats implements Serializable {

    private HashMap<String,Arvores> _arvores;
    private HashMap<String,Animais> _animais;

    private String _idHabitat;
    private String _nomeHabitat;
    private int _area;
    private int _numeroTratadores;

    public Habitats(String idHabitat, String nomeHabitat, int area) {
        _arvores = new HashMap<>();
        _animais = new HashMap<>();
        _numeroTratadores = 0;
        _idHabitat = idHabitat;
        _nomeHabitat = nomeHabitat;
        _area = area;
    }

    public void adicionarAnimal(Animais animal) {
        _animais.put(animal.getIdAnimal().toLowerCase(), animal);
    }

    public void removerAnimal(String idAnimal) {
        _animais.remove(idAnimal.toLowerCase());
    }

    public Animais contemAnimal(String idAnimal) {
        if (_animais.containsKey(idAnimal.toLowerCase())) {
            return _animais.get(idAnimal.toLowerCase());
        }
        return null;
    }

    public int getPopulacao() {
        return _animais.size();
    }
    
    public String getIdHabitat() {
        return _idHabitat;
    }

    public String getNomeHabitat() {
        return _nomeHabitat;
    }

    public int getArea() {
        return _area;
    }

    public void setArea(int area) {
        _area = area;
    }

    public int getNumeroTratadores() {
        return _numeroTratadores;
    }

    public void adicionaTratador() {
        _numeroTratadores++;
    }

    public void removeTratador() {
        _numeroTratadores--;
    }

    public double calculaSatisfacaoAnimal(String idEspecie) {
        
        int numeroAnimais = _animais.size();
        int iguais = 0;
        for (Animais animal: _animais.values()) {
            if (animal.getIdEspecie().equals(idEspecie)) {
                iguais++;
            } 
        }
        return 20 + 3*(iguais-1)  - 2*(numeroAnimais-iguais) + (_area/numeroAnimais);
    }



    public void plantarArvore(Arvores arvore) throws DuplicateTreeKeyExceptionCore {
        if (_arvores.containsKey(arvore.getIdArvore().toLowerCase())) {
            throw new DuplicateTreeKeyExceptionCore(arvore.getIdArvore());
        }
        _arvores.put(arvore.getIdArvore().toLowerCase(), arvore);
    }

    public int getNumeroArvores() {
        return _arvores.size();
    }


    public String toString() {
        return ("HABITAT|" + _idHabitat + "|" + _nomeHabitat + "|" + _area + "|" + _arvores.size());
    }

    public List<String> getInfoArvores() {
        List<String> info = new ArrayList<>();
        for (Arvores arvore : _arvores.values()) {
            info.add(arvore.toString());
            info.sort(new OrdenaID() {});
        }
        return info;
    }

    public List<String> getInfoAnimaisHabitat() {
        List<String> info = new ArrayList<>();

        for (Animais animal: _animais.values()) {
            info.add(animal.toString());
            info.sort(new OrdenaID() {});
        }
        return info;
    }

    public void alterarInfluenciaHabitat(String idEspecie,int inf) {
        for (Animais animal: _animais.values()) {
            if ((animal.getIdEspecie()).equals(idEspecie)) {
                animal.setInfluenciaHabitat(inf);
            }
        }
    }

    public double getTrabalhoHabitat() {
        double res = 0;
        for (Arvores arvore: _arvores.values()) {
            res += arvore.getEsforcoLimpeza();
        }
        return _area + 3*this.getPopulacao() + res;
    }
}
