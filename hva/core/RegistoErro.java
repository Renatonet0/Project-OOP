package hva.core;


public class RegistoErro extends Registo {

    public RegistoErro(String idVacina, String idVeterinario, String idEspecie, String idAnimal) {
        super(idVacina, idVeterinario, idEspecie, idAnimal);
    }

    public boolean isErro() {
        return true;
    }
}