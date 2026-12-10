package at.spengergasse.fizzbuzz;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class FizzBuzzTest {

    @CsvSource({
            "1,1",
            "2,2",
            "3,Fizz",
            "6,Fizz",
            "5,Buzz",
            "10,Buzz",
            "15,FizzBuzz",
            "30,FizzBuzz"
    })
    @ParameterizedTest
    void ensureThatCallingFizzBuzzReturnsProperValue(int input, String expected) {
        assertThat(FizzBuzz.fizzBuzz(input)).isEqualTo(expected);
    }

}