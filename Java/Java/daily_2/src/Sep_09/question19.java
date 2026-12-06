
// 19.	Write a Java program to sort an array of integers using the bubble sort algorithm

package Sep_09;

public class question19 {

	public static void main(String[] args) {
		 int[] arr = {69, 30, 81, 06, 26, 11, 90};
	        
	       int n = arr.length;
	        for (int i = 0; i < n-1; i++) {
	            for (int j = 0; j < n-i-1; j++) {
	                if (arr[j] > arr[j + 1]) {
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }
	        
	        System.out.println("Sorted arr:");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	    }

	}

