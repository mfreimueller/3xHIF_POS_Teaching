package at.spengergasse.fizzbuzz;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FizzBuzzTest {

    @Test
    void ensureThatCalling_1_Returns_1() {
        assertThat(FizzBuzz.fizzBuzz(1)).isEqualTo("1");
    }

    @Test
    void ensureThatCalling_2_Returns_2() {
        assertThat(FizzBuzz.fizzBuzz(2)).isEqualTo("2");
    }

}