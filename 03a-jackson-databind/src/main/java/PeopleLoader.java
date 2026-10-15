import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * PeopleLoader is, similar to MovieRepository, a class that loads
 * a JSON file and maps it onto Java objects (in this case: of records).
 * Note that in this case we even have nested objects (a Person has a Name,
 * which is a record too).
 */
public class PeopleLoader {

    /**
     * Factory method. Attempts to load a JSON object from a given
     * filePath into a list of MovieObjects. Note, that there are different
     * failure paths that we should guard against: invalid input Strings,
     * invalid paths. The ObjectMapper itself throws a range of exceptions
     * in the case of malformed JSON, so that's not our issue (here).
     */
    public static PeopleLoader forFile(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("filePath must be a non-blank String");
        }

        var path = Path.of(filePath);
        if (!Files.exists(path)) {
            // NOTE: always a good idea.
            throw new IllegalArgumentException("filePath must point towards a valid file.");
        }

        // ObjectMapper is a class provided by Jackson Databind, that deserializes
        // JSON data into Java objects.
        var objectMapper = new ObjectMapper();

        // When we want to deserialize a list of objects, we need to pass a
        // TypeReference to the ObjectMapper. TypeReference is a generic placeholder
        // object that 'remembers' the type of the object we want to deserialize.
        // If we didn't write new TypeReference<List<People>>(), ObjectMapper wouldn't
        // know what type of object we want to deserialize.
        var people = objectMapper.readValue(path, new TypeReference<List<People>>() {});

        // Given that this is a factory method, we construct a new instance of PeopleLoader
        // and return it.
        return new PeopleLoader(people);
    }

    private List<People> people;

    // Note that we don't provide a public constructor. Instead instances must
    // be created using the factory method forPath(...).
    private PeopleLoader(List<People> people) {
        this.people = people;
    }

    public List<People> getPeople() {
        return people;
    }
}
