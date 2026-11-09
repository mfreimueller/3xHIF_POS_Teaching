package at.spengergasse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class MissionServiceTest {

    private List<Mission> missions;
    private MissionService missionService;

    @BeforeEach
    void setUp() {
        // ARRANGE (runs before every test, so no test can influence another one)
        missions = List.of(
                new Mission("JUPI", "Jupiter", Status.TRAVELING, 500, List.of(
                        new Astronaut("Neil Down", Role.COMMANDER, 8),
                        new Astronaut("Story Teller", Role.PILOT, 2),
                        new Astronaut("Buzz Lightyear", Role.ENGINEER, 12))),
                new Mission("SUNS", "Sun", Status.FAILED, 1500, List.of(
                        new Astronaut("Frank Enstein", Role.COMMANDER, 4),
                        new Astronaut("Cy Nara", Role.SCIENTIST, 6),
                        new Astronaut("Buzz Lightyear", Role.PILOT, 12))),
                new Mission("ALPH", "Alpha Centauri", Status.PLANNING, 3000, List.of(
                        new Astronaut("Marsha Mellow", Role.COMMANDER, 5),
                        new Astronaut("Chip Munk", Role.PILOT, 1),
                        new Astronaut("Dave Bowman", Role.SCIENTIST, 9))),
                new Mission("ANDR", "Andromeda Galaxy", Status.COMPLETED, 100000, List.of(
                        new Astronaut("Joy Rider", Role.COMMANDER, 15),
                        new Astronaut("Joy Rider", Role.PILOT, 15))),
                new Mission("MARS", "Mars", Status.PLANNING, 210, List.of(
                        new Astronaut("Buzz Lightyear", Role.COMMANDER, 12),
                        new Astronaut("Marsha Mellow", Role.COMMANDER, 5),
                        new Astronaut("Chip Munk", Role.ENGINEER, 1))),
                new Mission("MOON", "Moon", Status.COMPLETED, 3, List.of(
                        new Astronaut("Neil Down", Role.COMMANDER, 8),
                        new Astronaut("Buzz Lightyear", Role.PILOT, 12))),
                new Mission("EURO", "Europa", Status.TRAVELING, 900, List.of(
                        new Astronaut("Dave Bowman", Role.COMMANDER, 9),
                        new Astronaut("Cy Nara", Role.SCIENTIST, 6),
                        new Astronaut("Neil Down", Role.PILOT, 8),
                        new Astronaut("Story Teller", Role.ENGINEER, 2))),
                new Mission("TITN", "Titan", Status.PLANNING, 400, List.of(
                        new Astronaut("Story Teller", Role.COMMANDER, 2),
                        new Astronaut("Chip Munk", Role.PILOT, 1))),
                new Mission("VEGA", "Vega", Status.PLANNING, 12000, List.of())
        );

        missionService = new MissionService(missions);
    }

    // A worked example: Arrange (setUp) - Act - Assert. Write your tests in the same style.
    @Test
    void ensureThatFindBestConnectedAstronautsReturnsNAstronauts() {
        // ACT
        var astronauts = missionService.findBestConnectedAstronauts(3);

        // ASSERT
        assertThat(astronauts).hasSize(3);
    }

    @Test
    void ensureThatFindBestConnectedAstronautsReturnsTheTopThreeAstronauts() {
        // ACT
        var astronauts = missionService.findBestConnectedAstronauts(3);

        // ASSERT
        assertThat(astronauts).containsExactly("Cy Nara", "Buzz Lightyear", "Neil Down");
    }
}
