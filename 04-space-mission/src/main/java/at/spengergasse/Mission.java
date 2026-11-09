package at.spengergasse;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record Mission(
        String code,
        String destination,
        Status status,
        long travelTime,
        List<Astronaut> crew
) {

    public Set<String> namesOfColleagues(String name) {
        return crew().stream()
                .filter(a -> !a.name().equalsIgnoreCase(name))
                .map(Astronaut::name)
                .collect(Collectors.toSet());
    }

}
