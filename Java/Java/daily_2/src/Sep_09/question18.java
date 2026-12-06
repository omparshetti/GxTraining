
// 18.	Write a Java program to find the maximum and minimum values in an array

package Sep_09;

public class question18 {

	public static void main(String[] args) {
		
		int[] arr = {3,6,87,21,53,20,94,26,11,30};
		
		int max=arr[0];
		int min=arr[0];
		
		for(int i=1; i<arr.length; i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		System.out.println(max);
		System.out.println(min);

	}

}
