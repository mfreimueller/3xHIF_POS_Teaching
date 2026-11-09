package at.spengergasse;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MissionService {

    private List<Mission> missions;

    public MissionService(List<Mission> missions) {
        this.missions = missions;
    }

    static void main() {
        List<String> names = List.of("Alice", "Bob", "Charlie");
        names.stream()
                .filter(n -> n.length() > 3)
                // .forEach(System.out::println);
                .forEach(name -> {
                    IO.println("Your name: " + name);
                });
    }

    /*
        * Only missions that have *launched* are considered. Missions that are still in `PLANNING` are ignored.
        * Two astronauts are *colleagues* if both are part of the crew of the same launched mission. Their
        roles don't matter.
        * An astronaut can hold more than one role in the same crew. Nobody is their own colleague.
        * For each astronaut, count their *different* colleagues. A colleague counts only *once*, no matter on
        how many missions they flew together.
        * Astronauts without any colleague are not part of the result.
        * The result contains the `n` astronauts with the most colleagues, most first.
        * If two or more astronauts have the same number of colleagues, they are sorted by name in alphabetical order.
        * If there are fewer than `n` astronauts, all of them are returned.
        * A negative `n` throws an `IllegalArgumentException`.
     */
    public List<String> findBestConnectedAstronauts(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be >= 0");
        }

        if (n == 0 || missions.isEmpty()) {
            return List.of();
        }

        var relevantMissions = missions.stream().filter(m -> m.status() != Status.PLANNING).toList();

        var astronautsWithColleagues = relevantMissions.stream()
                .map(this::findColleaguesInMission)
                .filter(a -> !a.values().isEmpty())
                .reduce(
                        new HashMap<String, Set<String>>(),
                        (map, e) -> {
                            for (var name : e.keySet()) {
//                                if (map.containsKey(name)) {
//                                    var existingList = map.get(name);
//                                    existingList.addAll(e.get(name));
//                                    map.put(name, existingList);
//                                } else {
//                                    map.put(name, e.get(name));
//                                }

                                map.merge(name, e.get(name), (a, b) -> {
                                    a.addAll(b);
                                    return a;
                                });
                            }

                            return map;
                        },
                        (m, m2) -> {
                            m.putAll(m2);
                            return m;
                        }
                );

        var astronautsColleagueCountMap = astronautsWithColleagues.entrySet().stream()
                .collect(
                        Collectors.toMap(Map.Entry::getKey, e -> e.getValue().size())
                );

        return astronautsWithColleagues.keySet().stream()
                .sorted(
                        Comparator.<String>comparingInt(astronautsColleagueCountMap::get).reversed()
                                .thenComparing(Comparator.naturalOrder())
                )
                .limit(n)
                .toList();
    }

    public Map<String, Set<String>> findColleaguesInMission(Mission mission) {
        return mission.crew().stream()
                .map(Astronaut::name)
                .distinct()
                .collect(Collectors.toMap(
                        Function.identity(),
                        mission::namesOfColleagues
                ));
    }

}
