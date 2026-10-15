public final class Fixtures {

    private static final String JSON_FILE = "/people.json";

    public static String jsonFile() {
        return Fixtures.class.getResource(JSON_FILE).getPath();
    }

    private Fixtures() {}
}
