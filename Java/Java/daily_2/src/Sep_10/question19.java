
// 19.	Given an array of integers, move all the 0s to the end while maintaining the relative order of the non-zero elements
//	    Input: [0,1,0,3,12]
//		Output: [1,3,12,0,0]

package Sep_10;

public class question19 {

	public static void main(String[] args) {

		int[] array = { 0, 1, 0, 3, 12 };

		for (int i = 0; i < array.length; i++) {
			for (int k = array.length - 1, j = k - 1; k > j && j >= 0; k--, j--) {
				if(array[j]==0) {
					int temp = array[j];
					array[j] = array[k];
					array[k] = temp;
				}
			}
		}
		
		for(int i=0; i<array.length;i++) {
			System.out.println(array[i]);
		}

	}

}
