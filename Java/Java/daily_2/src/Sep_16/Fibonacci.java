
//	You are tasked with creating a Java application that performs the following operations with the Fibonacci series:
//	1.	Generate Fibonacci Series:
//		Write a method to generate the first n Fibonacci numbers and store them in an ArrayList.
//	2.	Store Unique Fibonacci Numbers:
//		Convert the ArrayList to a TreeSet to ensure all numbers are unique and sorted.
//	3.	Calculate Advanced Statistics:
//		Compute the following statistics from the TreeSet:
//		The total number of unique Fibonacci numbers.
//		The maximum, minimum, average, and median values in the TreeSet.
//		The sum of all unique Fibonacci numbers.
//		Write a method to identify which of the unique Fibonacci numbers are prime and display them.
//	4.	Check for Membership:
//		Implement a method that checks if a given number is present in the TreeSet of unique Fibonacci numbers.
//	5.	Display Summary Report:
//		Create a summary report that includes:
//		A list of original Fibonacci numbers.
//		A list of transformed (squared) Fibonacci numbers.
//		The prime Fibonacci numbers.


package Sep_16;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Fibonacci {

    // 1. Generate Fibonacci Series
    public static List<Integer> generateFibonacci(int n) {
        List<Integer> fibonacciList = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            fibonacciList.add(a);
            int next = a + b;
            a = b;
            b = next;
        }
        return fibonacciList;
    }

    // 2. Store Unique Fibonacci Numbers
    public static TreeSet<Integer> storeUniqueFibonacci(List<Integer> fibonacciList) {
        return new TreeSet<>(fibonacciList);
    }

    // 3. Calculate Advanced Statistics
    public static void calculateStatistics(TreeSet<Integer> uniqueFibonacci) {
        int totalNumbers = uniqueFibonacci.size();
        int max = uniqueFibonacci.last();
        int min = uniqueFibonacci.first();
        double average = uniqueFibonacci.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        int sum = uniqueFibonacci.stream().mapToInt(Integer::intValue).sum();
        double median = calculateMedian(uniqueFibonacci);

        System.out.println("Total unique Fibonacci numbers: " + totalNumbers);
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
        System.out.println("Average value: " + average);
        System.out.println("Median value: " + median);
        System.out.println("Sum of all unique Fibonacci numbers: " + sum);

        List<Integer> primeFibonacci = uniqueFibonacci.stream().filter(Fibonacci::isPrime).collect(Collectors.toList());
        System.out.println("Prime Fibonacci numbers: " + primeFibonacci);
    }

    private static double calculateMedian(TreeSet<Integer> uniqueFibonacci) {
        List<Integer> list = new ArrayList<>(uniqueFibonacci);
        int size = list.size();
        if (size % 2 == 0) {
            return (list.get(size / 2 - 1) + list.get(size / 2)) / 2.0;
        } else {
            return list.get(size / 2);
        }
    }

    private static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    // 4. Check for Membership
    public static boolean checkMembership(TreeSet<Integer> uniqueFibonacci, int number) {
        return uniqueFibonacci.contains(number);
    }

    // 5. Display Summary Report
    public static void displaySummaryReport(List<Integer> fibonacciList, TreeSet<Integer> uniqueFibonacci) {
        System.out.println("Original Fibonacci numbers: " + fibonacciList);
        List<Integer> squaredFibonacci = fibonacciList.stream().map(x -> x * x).collect(Collectors.toList());
        System.out.println("Transformed (squared) Fibonacci numbers: " + squaredFibonacci);
        List<Integer> primeFibonacci = uniqueFibonacci.stream().filter(Fibonacci::isPrime).collect(Collectors.toList());
        System.out.println("Prime Fibonacci numbers: " + primeFibonacci);
    }

    public static void main(String[] args) {
        int n = 10; // Number of Fibonacci numbers to generate
        List<Integer> fibonacciList = generateFibonacci(n);
        TreeSet<Integer> uniqueFibonacci = storeUniqueFibonacci(fibonacciList);

        calculateStatistics(uniqueFibonacci);

        int numberToCheck = 5;
        System.out.println("Is " + numberToCheck + " a unique Fibonacci number? " + checkMembership(uniqueFibonacci, numberToCheck));

        displaySummaryReport(fibonacciList, uniqueFibonacci);
    }
}

