package hva.core;
import java.util.Comparator;

public interface OrdenaID extends Comparator<String> {

    @Override
    default int compare(String s1, String s2) {
        String part1 = s1.split("\\|")[1].trim();
        String part2 = s2.split("\\|")[1].trim();

        return (part1.toLowerCase()).compareTo(part2.toLowerCase());
    }
}
