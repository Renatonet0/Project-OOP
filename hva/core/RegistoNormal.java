package hva.core;

public class RegistoNormal extends Registo {

    public RegistoNormal(String idVacina, String idVeterinario, String idEspecie, String idAnimal) {
        super(idVacina, idVeterinario, idEspecie, idAnimal);
    }

    public boolean isErro() {
        return false;
    }

}