
//17.	Write a Java program to find union and intersection of multiple arrays
//		int[][] arrays = { {1, 3, 4, 5, 7}, {2, 3, 5, 6}, {3, 5, 7, 8, 9} };


package Sep_10;

public class question17 {

	public static void main(String[] args) {
		
		int[][] arrays = { {1, 3, 4, 5, 7}, {2, 3, 5, 6}, {3, 5, 7, 8, 9} };
//		
		
		System.out.println("Union of above arrays : ");
		Union(arrays);
		
		System.out.println("Union of above arrays : ");
//		Intersection(arrays);

	}
	
	
	public static void Union(int[][] arrays) {
		int[] result = new int[50];
		int i=0;
		for(int[] array : arrays) {
			for(int j : array) {
				if(!has(result, i, j)) {
					result[i] =j;
					i++;
				}
			}
			
		}
		
		for(int k=0; k< i; k++) {
			System.out.println(result[i] + " ");
		}
	}
	
	
	public static boolean has(int[] array, int input,int length) {
		for(int i=0; i<input; i++) {
			if(array[i]==input) {
				return true;
			}
		}
		return false;
	}

}
	
		
//		int[] ans= {};
//		int l=0;
////		for(int i=0; i<arrays.length; i++) {
//			//forarr[0][]{
//			int k = [0][0];
//			for
//			for
			
//		}
//			for(int j=0; j<arrays[i].length; j++) {
//				System.out.println(arrays[i][j] + " ");
//				
//				for(int k=0; k<arrays[i+1].length; k++) {
//					System.out.println("i is : "+i+" j is "+j+" k is "+k);
//					
////					if(arrays[i][j]==arrays[i+1][k]) {
//////						System.out.println("inside l"+ans[l]);
////						ans[l]=arrays[i][j];
////						System.out.println("inside l"+l);
////						l++;
//						
////					}
//				
//				}
				
//			}
//			System.out.println();
//		}
		
