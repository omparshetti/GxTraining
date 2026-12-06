package Oct_3;

import java.util.concurrent.CompletableFuture;

class AsyncClass{
	CompletableFuture<String> future3 = CompletableFuture.supplyAsync(()->{
		return "See you soon";
	});
	
	public void run() {
		System.out.println(future3.join());
	}
}

public class AsyncExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Info : ");
		
		CompletableFuture<String> future = CompletableFuture.supplyAsync(()->{
			return "Hi This is Om";
		}).thenApply(result -> result + " From GalaxE");
		
		CompletableFuture<Void> future2 = CompletableFuture.runAsync(()->{
			System.out.println("I Am From Solapur");
		});
		
		System.out.println(future.join());
		System.out.println(future2.join());
		
		AsyncClass example = new AsyncClass();
		example.run();
		
	}
}
