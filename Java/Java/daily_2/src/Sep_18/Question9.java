
// 9.	Write a Java program to create two threads where one thread prints even numbers and another thread prints odd numbers,
//		ensuring that they print numbers in the correct sequence (i.e., 1, 2, 3, 4, ...)

package Sep_18;

class NumberPrinter {
    private int number = 1;
    private final int MAX = 20; 

    public synchronized void printOdd() {
        while (number < MAX) {
            while (number % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.print(number + " ");
            number++;
            notify();
        }
    }

    public synchronized void printEven() {
        while (number < MAX) {
            while (number % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.print(number + " ");
            number++;
            notify();
        }
    }
}

public class Question9 {
    public static void main(String[] args) {
        NumberPrinter printer = new NumberPrinter();

        Thread oddThread = new Thread(printer::printOdd);
        Thread evenThread = new Thread(printer::printEven);

        oddThread.start();
        evenThread.start();
    }
}
