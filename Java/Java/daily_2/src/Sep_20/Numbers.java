package Sep_20;
import java.util.Scanner;

public class Numbers {

    // Armstrong Number 153 = 1*3 + 5*3 + 3*3
    public static boolean isArmstrong(int number) {
        int originalNumber = number;
        int numDigits = String.valueOf(number).length();
        int sum = 0;
        while (number != 0) {
            int digit = number % 10;
            sum += Math.pow(digit, numDigits);
            number /= 10;
        }
        return sum == originalNumber;
    }

    // Strong Number // sum of factorial is equal to that number Ex. 145 = 1! + 4+ + 5!
    public static boolean isStrong(int number) {
        int originalNumber = number;
        int sum = 0;
        while (number != 0) {
            int digit = number % 10;
            sum += factorial(digit);
            number /= 10;
        }
        return sum == originalNumber;
    }

    public static int factorial(int n) {
        if (n == 0) return 1;
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Perfect Number // sum of factors equal to that number
    public static boolean isPerfect(int number) {
        int sum = 0;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number;
    }

    // Amicable Numbers
    public static boolean areAmicable(int num1, int num2) {
        return sumOfDivisors(num1) == num2 && sumOfDivisors(num2) == num1;
    }

    public static int sumOfDivisors(int num) {
        int sum = 1;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                if (i == num / i) {
                    sum += i;
                } else {
                    sum += i + num / i;
                }
            }
        }
        return sum;
    }

    // Deficient Number //A number that is greater than the sum of its proper divisors
    public static boolean isDeficient(int number) {
        return sumOfDivisors(number) < number;
    }

    // Abundant Number // A number that is smaller than the sum of its proper divisors
    public static boolean isAbundant(int number) {
        return sumOfDivisors(number) > number;
    }

    // Automorphic Number // A number whose square ends in the same digits as the number itself
    public static boolean isAutomorphic(int number) {
        int square = number * number;
        return String.valueOf(square).endsWith(String.valueOf(number));
    }

    // Neon  // A number where the sum of digits of its square is equal to the number itself
    public static boolean isNeon(int number) {
        int square = number * number;
        int sum = 0;
        while (square != 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    // Buzz Number // A number that ends in 7 or is divisible by 7.
    public static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    // Harshad Number // sum of digits is the divisor of that number
    public static boolean isHarshad(int number) {
        int sum = 0;
        int temp = number;
        while (temp != 0) {
            sum += temp % 10;
            temp /= 10;
        }
        return number % sum == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        System.out.println("Is Armstrong Number: " + isArmstrong(number));
        System.out.println("Is Strong Number: " + isStrong(number));
        System.out.println("Is Perfect Number: " + isPerfect(number));
        System.out.println("Is Deficient Number: " + isDeficient(number));
        System.out.println("Is Abundant Number: " + isAbundant(number));
        System.out.println("Is Automorphic Number: " + isAutomorphic(number));
        System.out.println("Is Neon Number: " + isNeon(number));
        System.out.println("Is Buzz Number: " + isBuzz(number));
        System.out.println("Is Harshad Number: " + isHarshad(number));

        System.out.print("Enter two numbers to check Amicable: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println("Are Amicable Numbers: " + areAmicable(num1, num2));
    }
}

