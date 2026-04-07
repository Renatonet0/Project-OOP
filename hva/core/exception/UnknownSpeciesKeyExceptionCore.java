package hva.core.exception;

public class UnknownSpeciesKeyExceptionCore extends Exception {

    String _m;

    public UnknownSpeciesKeyExceptionCore(String m) {
        super(m);
        _m = m;
    }

    public String getEspecieId() {
        return _m;
    }
}