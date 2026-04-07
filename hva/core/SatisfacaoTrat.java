package hva.core;

import java.io.Serializable;

public class SatisfacaoTrat implements SatisfacaoFunc, Serializable {
    
    private Tratadores _tratador;

    public SatisfacaoTrat(Tratadores tratador) {
        _tratador = tratador;
    }

    @Override
    public double calculaSatisfacao() {
        double res = 0;

        for (Habitats esp: _tratador.getHabitats().values()) {
            res += esp.getTrabalhoHabitat()/esp.getNumeroTratadores();
        }

        return 300 - res;
    }
}
