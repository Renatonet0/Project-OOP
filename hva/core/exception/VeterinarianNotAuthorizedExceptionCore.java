package hva.core.exception;

public class VeterinarianNotAuthorizedExceptionCore extends Exception {
    String _idEspecie;
    public VeterinarianNotAuthorizedExceptionCore(String m, String n) {
        super(m);
        _idEspecie = n;
    }

    public String getIdEspecie() {
        return _idEspecie;
    }
}
