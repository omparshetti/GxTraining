
// 10.	Write a Java program that uses the Fork/Join framework to find the maximum element in an array of integers.
//		Implement a class that extends RecursiveTask<Integer>. 
//		This class should divide the array into smaller segments until the segment size is small enough 
//		(for example, 10 elements), at which point it should find the maximum using a simple loop.
//		Use the appropriate method to execute the tasks in parallel.

package Sep_19;

import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

public class Question10 extends RecursiveTask<Integer> {
    private static final int THRESHOLD = 10;
    private int[] array;
    private int start;
    private int end;

    public Question10(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start <= THRESHOLD) {
            return findMaxSequentially();
        } else {
            int mid = (start + end) / 2;
            Question10 leftTask = new Question10(array, start, mid);
            Question10 rightTask = new Question10(array, mid, end);
            invokeAll(leftTask, rightTask);
            return Math.max(leftTask.join(), rightTask.join());
        }
    }

    private Integer findMaxSequentially() {
        int max = array[start];
        for (int i = start + 1; i < end; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] array = {3, 5, 2, 9, 12, 7, 8, 15, 6, 4, 10, 1, 14, 11, 13};
        try (ForkJoinPool pool = new ForkJoinPool()) {
			Question10 task = new Question10(array, 0, array.length);
			int max = pool.invoke(task);
			System.out.println("The maximum element in the array is: " + max);
		}
    }
}

