
// 	16.	Write a Java program to remove duplicate elements from an array
//		int[] array = {4, 5, 9, 4, 2, 9, 5, 3, 1, 7};


package Sep_10;

public class question16 {

	public static void main(String[] args) {
		
		int[] array = {4, 5, 9, 4, 2, 9, 5, 3, 1, 7};
		
		for(int i=0; i<array.length; i++) {
			for(int j=1; j<array.length; j++) {
				if(array[i]==array[j]) {
					break;
				}
			}
		}

	}

}
