public final class MathUtil {

    /**
     * Calculates the binominal coefficient - requires to calculate all possible combinations
     * of size k in a list of elements of size n.
     * For theoretical foundation, see 4th grade AM (or 3rd grade? not sure).
     */
    public static int binominalCoefficient(int n, int k) {
        return factorize(n) / (factorize(k) * factorize(n - k));
    }

    /**
     * Factorization is the process of multiplying all numbers from n to 1.
     *
     * Example: 3! (read: two factorized) is 3*2*1=6.
     */
    public static int factorize(int n) {
        if (n <= 1) {
            return 1;
        }

        return n * factorize(n - 1);
    }

    private MathUtil() {

    }

}
