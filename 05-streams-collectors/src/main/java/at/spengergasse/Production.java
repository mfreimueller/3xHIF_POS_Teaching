package at.spengergasse;

/**
 * A production that is currently playing in one of Vienna's theatres.
 *
 * @param title           the title of the play
 * @param theatre         the name of the theatre that stages the production
 * @param genre           the genre of the production
 * @param durationMinutes the running time in minutes (including the interval)
 * @param ticketsSold     the number of tickets sold this season
 */
public record Production(
        String title,
        String theatre,
        Genre genre,
        int durationMinutes,
        int ticketsSold
) {

    /**
     * A production is "long" if it runs for at least two and a half hours.
     */
    public boolean isLong() {
        return durationMinutes >= 150;
    }
}
