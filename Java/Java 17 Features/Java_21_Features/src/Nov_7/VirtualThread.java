package Nov_7;

public class VirtualThread {

	public static void main(String[] args) {
		
		Thread virtualThread = Thread.ofVirtual().start(() -> {
			System.out.println("This is a virtual Thread");
		});
		
		System.out.println(virtualThread);
		
	}

}
