package MemoryManagement;

public class MemoryDemo {

	public void memoryDemo() {

		long heapSize = Runtime.getRuntime().totalMemory();
		long maxHeapSize = Runtime.getRuntime().maxMemory();
		long freeHeapSze = Runtime.getRuntime().freeMemory();

		System.out.println("Initial Heap size : " + heapSize);
		System.out.println("Maximum heap size : " + maxHeapSize);
		System.out.println("Free heap size : " + freeHeapSze);

		int[] largeArray = new int[1000000];
		System.out.println("After Allocation : ");
		System.out.println("Free heap size : " + Runtime.getRuntime().freeMemory());

	}

	public static void recursiveMethod(int count) {
		System.out.println("Recusive depth : " + count);
		while (count < 0) {
			recursiveMethod(count + 1);
			count++;
		}
	}
	
	public void stackMemoryDemo() {
		try{
			recursiveMethod(7);
		}catch (StackOverflowError e) {
			// TODO: handle exception
			System.out.println("Error happened!");
		}
	}

}
