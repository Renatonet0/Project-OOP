package hva.core;

import java.util.HashMap;

import hva.core.exception.NoResponsibilityExceptionCore;

public class Tratadores extends Funcionarios {

    private SatisfacaoFunc _satisfacao;
    private HashMap<String, Habitats> _habitats; 

    public Tratadores(String idTrat, String nomeTrat, Hotel hotel) {
        super(idTrat, nomeTrat, hotel);
        _habitats = new HashMap<>();
    }

    public void setSatisfacao(SatisfacaoFunc satisfacao) {
        _satisfacao = satisfacao;
    }

    @Override
    public void atribuirResponsabilidade(String idResp) throws NoResponsibilityExceptionCore {
        Habitats hab = super.getHotel().getHabitat(idResp);
        if (hab == null) {
            throw new  NoResponsibilityExceptionCore(super.getIdFuncionario(), idResp);
        }
        if (!_habitats.containsKey(idResp.toLowerCase())){
            _habitats.put(idResp.toLowerCase(), hab);
            hab.adicionaTratador();
        }
    }

    @Override
    public void removerResponsabilidade(String idHabitat) throws NoResponsibilityExceptionCore {
        if (!_habitats.containsKey(idHabitat.toLowerCase())) {
            throw new NoResponsibilityExceptionCore(super.getIdFuncionario(), idHabitat);
        }
        _habitats.get(idHabitat.toLowerCase()).removeTratador();
        _habitats.remove(idHabitat.toLowerCase());
    }

    public String toString() {
        if (_habitats.isEmpty()) {
            return ("TRT" + "|" + super.getIdFuncionario() + "|" + super.getNomeFuncionario());
        }

        String resp ="";
        int count = 0;
        int size = _habitats.size();

        for (String id : _habitats.keySet()) {
            Habitats habitat = _habitats.get(id);
            resp += habitat.getIdHabitat();
            if (++count < size) {
                resp+= ",";
            }
        }
        return ("TRT" + "|" + super.getIdFuncionario() + "|" + super.getNomeFuncionario() + "|" + resp);
    }  

    public HashMap<String, Habitats> getHabitats() {
        return _habitats;
    }

    public double calculaSatisfacao() {
        return _satisfacao.calculaSatisfacao();
    }
}
