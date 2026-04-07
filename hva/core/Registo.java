package hva.core;
import java.io.*;

public abstract class Registo implements Serializable {
    String _idVacina;
    String _idVeterinario;
    String _idEspecie;
    String _idAnimal;

    public Registo(String idVacina, String idVeterinario, String idEspecie, String idAnimal) {
        _idVacina = idVacina;
        _idVeterinario = idVeterinario;
        _idEspecie = idEspecie;
        _idAnimal = idAnimal;
    }

    public abstract boolean isErro();

    public String toString() {
        return "REGISTO-VACINA|" + _idVacina + "|" + _idVeterinario + "|" + _idEspecie;
    }

}
