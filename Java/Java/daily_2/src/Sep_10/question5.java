
// 5.	Write a Java method to find the first non-repeating character in a string “chocolate”

package Sep_10;

public class question5 {
	
	public static void main(String[] args) {
		String choko = "chocolate";
		int count=0;
		
		
		for(int i=0; i<choko.length(); i++) {
			count=0;
			for(int j=i+1; j<choko.length(); j++) {
				if(choko.charAt(i)==choko.charAt(j)) {
					count=1;
					break;
				}
				else {
					count=0;
				}
			}
		
			if(count==0) {
			
				System.out.println(choko.charAt(i));
				break;
			}
		}
	}
}
