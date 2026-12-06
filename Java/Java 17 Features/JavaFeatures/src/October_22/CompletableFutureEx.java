package October_22;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureEx {

	public static void main(String[] args) {

		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
			return "This is Supply Async";
		});

		try {
			System.out.println(future.get());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		CompletableFuture<Void> futureTwo = CompletableFuture.runAsync(() -> {
			System.out.println("This is Run Async");
		});
		futureTwo.join();

		// thenApply -
		// Transforms the result of a CompletableFuture when it completes.

		// thenRun -
		// method is used to execute a Runnable action after a CompletableFuture
		// completes, regardless of the result.
		// This is useful for running tasks that do not depend on the result of the
		// CompletableFuture.
		CompletableFuture.supplyAsync(() -> "Hi").thenApply(result -> result + " World")
				.thenAccept(c -> System.out.println("Printing..." + c)).thenRun(System.out::println);

		// thenCombine()
		// Combines the results of two CompletableFutures when both complete.

		CompletableFuture<String> future4 = CompletableFuture.supplyAsync(() -> "Hello");
		CompletableFuture<String> future5 = CompletableFuture.supplyAsync(() -> "Om");
		future4.thenCombine(future5, (res1, res2) -> res1 + " " + res2).thenAccept(System.out::println);

		// thenCompose()
		// Chains another CompletableFuture based on the result of the first
		CompletableFuture.supplyAsync(() -> "This is ")
				.thenCompose(result -> CompletableFuture.supplyAsync(() -> result + "World"))
				.thenAccept(System.out::println);

		// use thenCombine when you have two independent tasks and want to combine their
		// results,
		// and use thenCompose when you need to chain tasks where the second task
		// depends on the result of the first.

		// exceptionally()
		// Handles exceptions that occur during the computation.
		CompletableFuture<String> future8 = CompletableFuture.supplyAsync(() -> "Euuu...");

		future8.exceptionally(ex -> {
			System.out.println("Exception : " + ex.getMessage());
			return "Default value...";
		}).thenAccept(System.out::println);

		future8.whenComplete((result, ex) -> {
			if (ex != null) {
				System.out.println("Exception : " + ex.getMessage());
			} else {
				System.out.println("Result : " + result);
			}
		});

		// forkjoin pool
		// A specialized implementation of ExecutorService that uses a work-stealing
		// algorithm
		// to balance the load among worker threads.
		// It manages a pool of worker threads, each with its own deque (double-ended
		// queue) for storing tasks.
		
//		int[] array = new int[10];
//		int sum = 0;
//
//		for (int i = 0; i < array.length; i++) {
//			array[i] = i + 1;
//			sum = sum + array[i];
//		}
//		
//		ForkJoinPool pool = new ForkJoinPool();
		
		

	}

}
