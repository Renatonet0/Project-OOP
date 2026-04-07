package hva.core;
import java.util.Comparator;

public interface Ordena extends Comparator<String> {

    @Override
    default int compare(String s1, String s2) {

        return (s1.toLowerCase()).compareTo(s2.toLowerCase());
    }
}
