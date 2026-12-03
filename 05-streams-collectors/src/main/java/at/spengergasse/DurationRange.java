package at.spengergasse;

/**
 * The running times of the shortest and the longest production of a theatre.
 *
 * @param shortestMinutes the running time of the shortest production in minutes
 * @param longestMinutes  the running time of the longest production in minutes
 */
public record DurationRange(int shortestMinutes, int longestMinutes) {

    /**
     * How many minutes lie between the shortest and the longest production?
     */
    public int spanMinutes() {
        return longestMinutes - shortestMinutes;
    }
}
