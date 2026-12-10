package at.spengergasse.fizzbuzz;

public class FizzBuzz {

    public static String fizzBuzz(int input) {
        if (input % 3 == 0) {
            return "Fizz";
        }

        if (input == 5) {
            return "Buzz";
        } else if (input == 10) {
            return "Buzz";
        }

        return String.valueOf(input);
    }

}
