package at.spengergasse;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Answers questions about the productions of this theatre season.
 */
public class TheatreService {

    private final List<Production> productions;

    public TheatreService(List<Production> productions) {
        this.productions = List.copyOf(productions);
    }

    // =====================================================================
    // 1. reduce: combine ALL elements into ONE single value
    // =====================================================================

    /**
     * How many tickets were sold in the whole season?
     */
    public int totalTicketsSold() {
        return productions.stream()
                .map(Production::ticketsSold)
//                .reduce(0, (acc, val) -> acc + val);
                .reduce(0, Integer::sum);
    }

    /**
     * Which production sold the most tickets? On a tie, the production that comes first in the list wins.
     * Empty Optional if there are no productions.
     */
    public Optional<Production> bestseller() {
        return productions.stream()
                .reduce((cur, next) -> (cur.ticketsSold() > next.ticketsSold()) ? cur : next);
    }

    // =====================================================================
    // 2. toMap: build a Map with exactly ONE value per key
    // =====================================================================

    /**
     * The number of tickets sold for each production, by title.
     * e.g. {Hamlet=1200, Der Talisman=800, Woyzeck=400, ...}
     */
    public Map<String, Integer> ticketsByTitle() {
        return productions.stream()
                .collect(Collectors.toMap(Production::title, Production::ticketsSold));
    }

    /**
     * How many tickets did each theatre sell? (same result as ticketsPerTheatre() below, but with toMap)
     */
    public Map<String, Integer> ticketsPerTheatreWithToMap() {
        return productions.stream()
                .collect(Collectors.toMap(Production::theatre,
                        Production::ticketsSold,
//                        (oldVal, newVal) -> oldVal + newVal));
                        Integer::sum));
    }

    // =====================================================================
    // 3. groupingBy: classify elements into a Map<Key, List<Element>>
    // =====================================================================

    /**
     * All productions, grouped by their theatre.
     * e.g. {Burgtheater=[Hamlet, Der Talisman, Maria Stuart], Volksoper=[...], ...}
     */
    public Map<String, List<Production>> productionsByTheatre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::theatre));
    }

    /**
     * All productions, grouped by their genre.
     */
    public Map<Genre, List<Production>> productionsByGenre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::genre));
    }

    // =====================================================================
    // 4. groupingBy with a downstream collector:
    //    what do we want to have as VALUE instead of a List<Production>?
    // =====================================================================

    /**
     * How many productions does each theatre stage?
     */
    public Map<String, Long> productionCountPerTheatre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::theatre,
                        Collectors.counting()));
    }

    /**
     * How many tickets did each theatre sell?
     */
    public Map<String, Integer> ticketsPerTheatre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::theatre,
                        Collectors.summingInt(Production::ticketsSold)));
    }

    /**
     * What is the average running time (in minutes) per genre?
     */
    public Map<Genre, Double> averageDurationPerGenre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::genre,
                        Collectors.averagingInt(Production::durationMinutes)));
    }

    /**
     * The TITLES of the productions per theatre (not the whole Production objects).
     * e.g. {Burgtheater=[Hamlet, Der Talisman, Maria Stuart], ...}
     */
    public Map<String, List<String>> titlesPerTheatre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::theatre,
                        Collectors.mapping(Production::title, Collectors.toList())));
    }

    /**
     * The bestseller of each theatre.
     */
    public Map<String, Optional<Production>> bestsellerPerTheatre() {
        return productions.stream()
                .collect(Collectors.groupingBy(Production::theatre,
                        Collectors.maxBy(Comparator.comparingInt(Production::ticketsSold))));
    }

    /**
     * The running time of the shortest and the longest production of each theatre.
     * e.g. {Burgtheater=DurationRange[shortestMinutes=95, longestMinutes=180], ...}
     * <p>
     * summarizingInt computes count, sum, min, max and average in ONE pass (IntSummaryStatistics).
     * collectingAndThen adds an extra "finish" step: we only keep min and max.
     */
    public Map<String, DurationRange> longestAndShortestProductionsPerTheatre() {
        return productions.stream()
                .collect(
                        Collectors.groupingBy(Production::theatre,
                                Collectors.collectingAndThen(
                                        Collectors.summarizingInt(Production::durationMinutes),
                                        stats -> new DurationRange(stats.getMin(), stats.getMax())
                                ))
                );
    }

    // =====================================================================
    // 5. partitioningBy: split into exactly TWO groups (true / false)
    // =====================================================================

    /**
     * Splits the productions into long ones (key true) and short ones (key false).
     */
    public Map<Boolean, List<Production>> partitionByLength() {
        return productions.stream()
//                .collect(Collectors.partitioningBy((a) -> a.durationMinutes() > 100));
                .collect(Collectors.partitioningBy(Production::isLong));
    }

    // =====================================================================
    // 6. partitioningBy with a downstream collector
    // =====================================================================

    /**
     * How many productions are hits, i.e. sold at least 1000 tickets (key true), how many aren't (key false)?
     */
    public Map<Boolean, Long> countHits() {
        return productions.stream()
                .collect(Collectors.partitioningBy(
                        p -> p.ticketsSold() >= 1000,
                        Collectors.counting()));
    }

    /**
     * How many tickets did the long (key true) and the short (key false) productions sell?
     */
    public Map<Boolean, Integer> ticketsByLength() {
        return productions.stream()
                .collect(Collectors.partitioningBy(
                        Production::isLong,
                        Collectors.summingInt(Production::ticketsSold)));
    }

    /**
     * The titles of the long (key true) and the short (key false) productions.
     */
    public Map<Boolean, List<String>> titlesByLength() {
        return productions.stream()
                .collect(Collectors.partitioningBy(
                        Production::isLong,
                        Collectors.mapping(Production::title, Collectors.toList())));
    }
}
