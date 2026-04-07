package hva.core;

import java.io.Serializable;

public class SatisfacaoVet implements SatisfacaoFunc, Serializable {

    private Veterinarios _vet;
    public SatisfacaoVet(Veterinarios vet) {
        _vet = vet;
    }
    
    @Override
    public double calculaSatisfacao() {

        double res = 0;

        for (Especies esp: _vet.getEspecies().values()) {
            res += esp.getPopulacao()/esp.getNumeroVeterinarios();
        }
        return 20 - res;
    }
}
