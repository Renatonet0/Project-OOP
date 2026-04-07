package hva.core;
import java.util.*;

import hva.core.exception.NoResponsibilityExceptionCore;

public class Veterinarios extends Funcionarios {

    private SatisfacaoFunc _satisfacao;
    private HashMap<String, Especies> _especies; 
    private List<Registo> _registo;

    public Veterinarios(String idVet, String nomeVet, Hotel hotel) {
        super(idVet, nomeVet, hotel);
        _especies = new HashMap<>();
        _registo = new ArrayList<Registo>();
    }

    public void setSatisfacao(SatisfacaoFunc satisfacao) {
        _satisfacao = satisfacao;
    }

    @Override
    public void atribuirResponsabilidade(String idResp) throws NoResponsibilityExceptionCore {
        Especies esp = super.getHotel().getEspecie(idResp);
        if (esp == null) {
            throw new  NoResponsibilityExceptionCore(super.getIdFuncionario(), idResp);
        }
        if (!_especies.containsKey(idResp.toLowerCase())) {
            _especies.put(idResp.toLowerCase(), esp);
            esp.adicionaVeterinario();
        }
    }

    @Override
    public void removerResponsabilidade(String idEspecie) throws NoResponsibilityExceptionCore {
        if (!_especies.containsKey(idEspecie.toLowerCase())) {
            throw new NoResponsibilityExceptionCore(super.getIdFuncionario(), idEspecie);
        }
        _especies.get(idEspecie.toLowerCase()).removeVeterinario();
        _especies.remove(idEspecie.toLowerCase());
    }

    @Override
    public String toString() {
        //
        List<String> especiesResp = new ArrayList<>();
        //
        if (_especies.isEmpty()) {
            return ("VET" + "|" + super.getIdFuncionario() + "|" + super.getNomeFuncionario());
        }

        String resp ="";
        int count = 0;
        int size = _especies.size();
        for (Especies esp: _especies.values()) {
            especiesResp.add(esp.getIdEspecie());
        }
        especiesResp.sort(new Ordena() {});
        
        for (String id : especiesResp) {
            resp += id;
            if (++count < size) {
                resp+= ",";
            }
         }
        return ("VET" + "|" + super.getIdFuncionario() + "|" + super.getNomeFuncionario() + "|" + resp);
    }  


    public boolean contemId(String idEspecie) {
        if (_especies.containsKey(idEspecie.toLowerCase())) {
            return true;
        }
        return false;
    }

    public void addRegisto(Registo reg) {
        _registo.add(reg);
    }

    public List<String> getRegisto() {
        List<String> info = new ArrayList<>();

        for (Registo reg: _registo) {
            info.add(reg.toString());
        }
        return info;
    }

    public HashMap<String, Especies> getEspecies() {
        return _especies;
    }

    @Override
    public double calculaSatisfacao() {
        return _satisfacao.calculaSatisfacao();
    }
}


