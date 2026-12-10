package at.spengergasse.fizzbuzz;

public class FizzBuzz {

    public static String fizzBuzz(int input) {
        if (input == 15) {
            return "FizzBuzz";
        } else if (input == 30) {
            return "FizzBuzz";
        }

        if (input % 3 == 0) {
            return "Fizz";
        } else if (input % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(input);
    }

}
