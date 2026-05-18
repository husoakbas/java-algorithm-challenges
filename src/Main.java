
/**
 * The Main class contains the entry point and algorithmic solutions
 * for number theory problems.
 */
public class Main {
    /**
     * Determines whether a given number is a perfect number and
     * prints the result to the console.
     * <p>
     * A perfect number is a positive integer that is equal to the sum
     * of its positive proper divisors (excluding the number itself).
     * This method uses a $O(\sqrt{N})$ optimized approach for efficiency.
     * </p>
     *
     * @param number the integer to be checked for perfection
     */
    static void findPerfectNumber(int number) {

        int total = 1;

        if (number <=1){
            System.out.println(number + " is not a perfect number.");
            return;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {

            if (number % i == 0) {

                total += i;

                if (i != number / i) {

                    total += number / i;
                }

            }

        }

        if (total == number) {

            System.out.println(number + " is a perfect number !");
        } else {

            System.out.println(number + " is not a perfect number !");
        }

    }

    public static void main(String[] args) {

        findPerfectNumber(9);

    }
}