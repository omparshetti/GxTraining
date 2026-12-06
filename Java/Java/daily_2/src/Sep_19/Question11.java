
// 11.	CompletableFuture, Provide an example where you calculate the square of a number 
//		and then compute the sum of the squares of two numbers asynchronously. 
//		Include error handling in your example.

package Sep_19;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Question11{
    public static void main(String[] args) {
        int number1 = 3;
        int number2 = 4;

        // Calculate the square of number1 asynchronously
        CompletableFuture<Integer> squareFuture1 = CompletableFuture.supplyAsync(() -> {
            return calculateSquare(number1);
        });

        // Calculate the square of number2 asynchronously
        CompletableFuture<Integer> squareFuture2 = CompletableFuture.supplyAsync(() -> {
            return calculateSquare(number2);
        });

        // Compute the sum of the squares of number1 and number2 asynchronously
        CompletableFuture<Integer> sumOfSquaresFuture = squareFuture1.thenCombine(squareFuture2, (square1, square2) -> {
            return square1 + square2;
        });

        // Handle the result and exceptions
        sumOfSquaresFuture.whenComplete((result, exception) -> {
            if (exception != null) {
                System.err.println("An error occurred: " + exception.getMessage());
            } else {
                System.out.println("The sum of the squares is: " + result);
            }
        });

        // Wait for the result to ensure the program doesn't terminate prematurely
        try {
            sumOfSquaresFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            System.err.println("An error occurred while waiting for the result: " + e.getMessage());
        }
    }

    private static int calculateSquare(int number) {
        return number * number;
    }
}

