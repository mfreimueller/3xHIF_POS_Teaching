import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class MathUtilTest {

    @CsvSource({
            "1,1,1",
            "2,1,2",
            "3,1,3",
            "3,3,1",
            "5,3,10",
            "10,2,45"
    })
    @ParameterizedTest
    void binominalCoefficient(int n, int k, int expected) {
        assertThat(MathUtil.binominalCoefficient(n, k)).isEqualTo(expected);
    }

    @CsvSource({
            "1,1",
            "2,2",
            "3,6",
            "4,24",
            "5,120"
    })
    @ParameterizedTest
    void ensureThatFactorizeWorksAsExpected(int i, int expected) {
        assertThat(MathUtil.factorize(i)).isEqualTo(expected);
    }
}