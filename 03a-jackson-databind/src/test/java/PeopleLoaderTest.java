import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

// Some tests to make sure our PeopleLoader works as expected.
class PeopleLoaderTest {

    @Test
    void ensureThatLoadForLoadsAValidJsonFile() {
        var peopleLoader = PeopleLoader.forFile(Fixtures.jsonFile());
        assertThat(peopleLoader).extracting(PeopleLoader::getPeople).extracting(List::size).isEqualTo(4);
    }

    @Test
    void ensureThatLoadForCorrectlyMapsNestedObjects() {
        var peopleLoader = PeopleLoader.forFile(Fixtures.jsonFile());
        assertThat(peopleLoader)
                .extracting(PeopleLoader::getPeople)
                .extracting(List::getFirst)
                .extracting(People::name)
                .extracting(Name::firstname)
                .isEqualTo("Richard");
    }

    @Test
    void ensureThatLoadForFailsForNullString() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PeopleLoader.forFile(null));
    }

    @Test
    void ensureThatLoadForFailsForEmptyString() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PeopleLoader.forFile(""));
    }

    @Test
    void ensureThatLoadForFailsForBlankString() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PeopleLoader.forFile("    "));
    }

    @Test
    void ensureThatLoadForFailsForInvalidFilePath() {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> PeopleLoader.forFile(Fixtures.jsonFile() + ".bak"));
    }
}