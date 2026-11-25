package at.spengergasse;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * Which production sold the most tickets? On a tie, the production that comes first in the list wins.
     * Empty Optional if there are no productions.
     */
    public Optional<Production> bestseller() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    // =====================================================================
    // 2. toMap: build a Map with exactly ONE value per key
    // =====================================================================

    /**
     * The number of tickets sold for each production, by title.
     * e.g. {Hamlet=1200, Der Talisman=800, Woyzeck=400, ...}
     */
    public Map<String, Integer> ticketsByTitle() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * How many tickets did each theatre sell? (same result as ticketsPerTheatre() below, but with toMap)
     */
    public Map<String, Integer> ticketsPerTheatreWithToMap() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    // =====================================================================
    // 3. groupingBy: classify elements into a Map<Key, List<Element>>
    // =====================================================================

    /**
     * All productions, grouped by their theatre.
     * e.g. {Burgtheater=[Hamlet, Der Talisman, Maria Stuart], Volksoper=[...], ...}
     */
    public Map<String, List<Production>> productionsByTheatre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * All productions, grouped by their genre.
     */
    public Map<Genre, List<Production>> productionsByGenre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    // =====================================================================
    // 4. groupingBy with a downstream collector:
    //    what do we want to have as VALUE instead of a List<Production>?
    // =====================================================================

    /**
     * How many productions does each theatre stage?
     */
    public Map<String, Long> productionCountPerTheatre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * How many tickets did each theatre sell?
     */
    public Map<String, Integer> ticketsPerTheatre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * What is the average running time (in minutes) per genre?
     */
    public Map<Genre, Double> averageDurationPerGenre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * The TITLES of the productions per theatre (not the whole Production objects).
     * e.g. {Burgtheater=[Hamlet, Der Talisman, Maria Stuart], ...}
     */
    public Map<String, List<String>> titlesPerTheatre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * The bestseller of each theatre.
     */
    public Map<String, Optional<Production>> bestsellerPerTheatre() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    // =====================================================================
    // 5. partitioningBy: split into exactly TWO groups (true / false)
    // =====================================================================

    /**
     * Splits the productions into long ones (key true) and short ones (key false).
     */
    public Map<Boolean, List<Production>> partitionByLength() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    // =====================================================================
    // 6. partitioningBy with a downstream collector
    // =====================================================================

    /**
     * How many productions are hits, i.e. sold at least 1000 tickets (key true), how many aren't (key false)?
     */
    public Map<Boolean, Long> countHits() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * How many tickets did the long (key true) and the short (key false) productions sell?
     */
    public Map<Boolean, Integer> ticketsByLength() {
        throw new UnsupportedOperationException("TODO: live-code");
    }

    /**
     * The titles of the long (key true) and the short (key false) productions.
     */
    public Map<Boolean, List<String>> titlesByLength() {
        throw new UnsupportedOperationException("TODO: live-code");
    }
}
