package at.spengergasse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.*;

class TheatreServiceTest {

    private TheatreService service;

    @BeforeEach
    void setUp() {
        // ARRANGE
        //  title            theatre      genre    minutes  tickets
        //  Hamlet           Burgtheater  DRAMA    180      1200
        //  Der Talisman     Burgtheater  COMEDY    95       800
        //  Maria Stuart     Burgtheater  DRAMA    150       500
        //  Die Zauberflöte  Volksoper    OPERA    165      1500
        //  My Fair Lady     Volksoper    MUSICAL  170       900
        //  Der Revisor      Josefstadt   COMEDY   110       700
        //  Cabaret          Josefstadt   MUSICAL  140      1500
        //  Woyzeck          Josefstadt   DRAMA     90       400
        service = new TheatreService(List.of(
                new Production("Hamlet", "Burgtheater", Genre.DRAMA, 180, 1200),
                new Production("Der Talisman", "Burgtheater", Genre.COMEDY, 95, 800),
                new Production("Maria Stuart", "Burgtheater", Genre.DRAMA, 150, 500),
                new Production("Die Zauberflöte", "Volksoper", Genre.OPERA, 165, 1500),
                new Production("My Fair Lady", "Volksoper", Genre.MUSICAL, 170, 900),
                new Production("Der Revisor", "Josefstadt", Genre.COMEDY, 110, 700),
                new Production("Cabaret", "Josefstadt", Genre.MUSICAL, 140, 1500),
                new Production("Woyzeck", "Josefstadt", Genre.DRAMA, 90, 400)
        ));
    }

    // ---------------------------------------------------------------- reduce

    @Test
    void totalTicketsSoldSumsUpAllTickets() {
        assertThat(service.totalTicketsSold()).isEqualTo(7500);
    }

    @Test
    void totalTicketsSoldIsZeroWithoutProductions() {
        assertThat(new TheatreService(List.of()).totalTicketsSold()).isZero();
    }

    @Test
    void bestsellerIsTheFirstProductionWithTheMostTickets() {
        // Die Zauberflöte and Cabaret both sold 1500 -> Die Zauberflöte comes first
        assertThat(service.bestseller())
                .map(Production::title)
                .contains("Die Zauberflöte");
    }

    @Test
    void bestsellerIsEmptyWithoutProductions() {
        assertThat(new TheatreService(List.of()).bestseller()).isEmpty();
    }

    // ---------------------------------------------------------------- toMap

    @Test
    void ticketsByTitleMapsEveryProductionToItsTickets() {
        assertThat(service.ticketsByTitle())
                .hasSize(8)
                .containsEntry("Hamlet", 1200)
                .containsEntry("Woyzeck", 400)
                .containsEntry("Cabaret", 1500);
    }

    @Test
    void ticketsPerTheatreWithToMapMergesTheTicketsOfEachTheatre() {
        assertThat(service.ticketsPerTheatreWithToMap())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "Burgtheater", 2500,
                        "Volksoper", 2400,
                        "Josefstadt", 2600));
    }

    // ---------------------------------------------------------------- groupingBy

    @Test
    void productionsByTheatreContainsEveryTheatreWithItsProductions() {
        Map<String, List<Production>> result = service.productionsByTheatre();

        assertThat(result).containsOnlyKeys("Burgtheater", "Volksoper", "Josefstadt");
        assertThat(result.get("Volksoper"))
                .extracting(Production::title)
                .containsExactly("Die Zauberflöte", "My Fair Lady");
    }

    @Test
    void productionsByGenreContainsEveryGenreWithItsProductions() {
        Map<Genre, List<Production>> result = service.productionsByGenre();

        assertThat(result).hasSize(4);
        assertThat(result.get(Genre.DRAMA))
                .extracting(Production::title)
                .containsExactly("Hamlet", "Maria Stuart", "Woyzeck");
    }

    // ---------------------------------------------------------------- groupingBy + downstream

    @Test
    void productionCountPerTheatreCountsTheProductionsOfEachTheatre() {
        assertThat(service.productionCountPerTheatre())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "Burgtheater", 3L,
                        "Volksoper", 2L,
                        "Josefstadt", 3L));
    }

    @Test
    void ticketsPerTheatreSumsUpTheTicketsOfEachTheatre() {
        assertThat(service.ticketsPerTheatre())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "Burgtheater", 2500,
                        "Volksoper", 2400,
                        "Josefstadt", 2600));
    }

    @Test
    void averageDurationPerGenreCalculatesTheAverageOfEachGenre() {
        assertThat(service.averageDurationPerGenre())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        Genre.DRAMA, 140.0,
                        Genre.COMEDY, 102.5,
                        Genre.MUSICAL, 155.0,
                        Genre.OPERA, 165.0));
    }

    @Test
    void titlesPerTheatreContainsOnlyTheTitles() {
        assertThat(service.titlesPerTheatre())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "Burgtheater", List.of("Hamlet", "Der Talisman", "Maria Stuart"),
                        "Volksoper", List.of("Die Zauberflöte", "My Fair Lady"),
                        "Josefstadt", List.of("Der Revisor", "Cabaret", "Woyzeck")));
    }

    @Test
    void bestsellerPerTheatreFindsTheBestProductionOfEachTheatre() {
        var result = service.bestsellerPerTheatre();

        assertThat(result.get("Burgtheater")).map(Production::title).contains("Hamlet");
        assertThat(result.get("Volksoper")).map(Production::title).contains("Die Zauberflöte");
        assertThat(result.get("Josefstadt")).map(Production::title).contains("Cabaret");
    }

    @Test
    void longestAndShortestProductionsPerTheatreFindsTheDurationRangeOfEachTheatre() {
        // Burgtheater: 180, 95, 150   Volksoper: 165, 170   Josefstadt: 110, 140, 90
        assertThat(service.longestAndShortestProductionsPerTheatre())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        "Burgtheater", new DurationRange(95, 180),
                        "Volksoper", new DurationRange(165, 170),
                        "Josefstadt", new DurationRange(90, 140)));
    }

    @Test
    void longestAndShortestProductionsPerTheatreWithOneProductionHasTheSameMinAndMax() {
        var oneProduction = new TheatreService(List.of(
                new Production("Woyzeck", "Josefstadt", Genre.DRAMA, 90, 400)));

        DurationRange range = oneProduction.longestAndShortestProductionsPerTheatre().get("Josefstadt");

        assertThat(range).isEqualTo(new DurationRange(90, 90));
        assertThat(range.spanMinutes()).isZero();
    }

    @Test
    void summarizingIntGivesAllStatisticsOfATheatreAtOnce() {
        // what summarizingInt computes BEFORE collectingAndThen keeps only min and max
        IntSummaryStatistics burgtheater = List.of(180, 95, 150).stream()
                .collect(Collectors.summarizingInt(Integer::intValue));

        assertThat(burgtheater.getCount()).isEqualTo(3);
        assertThat(burgtheater.getSum()).isEqualTo(425);
        assertThat(burgtheater.getMin()).isEqualTo(95);
        assertThat(burgtheater.getMax()).isEqualTo(180);
        assertThat(burgtheater.getAverage()).isCloseTo(141.67, within(0.01));
    }

    // ---------------------------------------------------------------- partitioningBy

    @Test
    void partitionByLengthSplitsIntoLongAndShortProductions() {
        Map<Boolean, List<Production>> result = service.partitionByLength();

        assertThat(result.get(true))
                .extracting(Production::title)
                .containsExactly("Hamlet", "Maria Stuart", "Die Zauberflöte", "My Fair Lady");
        assertThat(result.get(false))
                .extracting(Production::title)
                .containsExactly("Der Talisman", "Der Revisor", "Cabaret", "Woyzeck");
    }

    @Test
    void partitionByLengthAlwaysContainsBothKeys() {
        // only short productions -> the key "true" is still there, with an empty list
        var shortOnly = new TheatreService(List.of(
                new Production("Woyzeck", "Josefstadt", Genre.DRAMA, 90, 400)));

        Map<Boolean, List<Production>> result = shortOnly.partitionByLength();

        assertThat(result).containsOnlyKeys(true, false);
        assertThat(result.get(true)).isEmpty();
    }

    // ---------------------------------------------------------------- partitioningBy + downstream

    @Test
    void countHitsCountsProductionsWithAndWithoutAtLeast1000Tickets() {
        assertThat(service.countHits())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        true, 3L,
                        false, 5L));
    }

    @Test
    void ticketsByLengthSumsUpTheTicketsOfLongAndShortProductions() {
        assertThat(service.ticketsByLength())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        true, 4100,
                        false, 3400));
    }

    @Test
    void titlesByLengthContainsOnlyTheTitles() {
        assertThat(service.titlesByLength())
                .containsExactlyInAnyOrderEntriesOf(Map.of(
                        true, List.of("Hamlet", "Maria Stuart", "Die Zauberflöte", "My Fair Lady"),
                        false, List.of("Der Talisman", "Der Revisor", "Cabaret", "Woyzeck")));
    }
}
