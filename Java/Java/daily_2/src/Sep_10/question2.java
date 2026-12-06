
// 2.	Write a Java method to reverse a string for “GALAXESOLUTIONS” 

package Sep_10;

public class question2 {

	public static void main(String[] args) {
		
		String galaxe = "GALAXESOLUTIONS";
		
		StringBuilder sb = new StringBuilder(galaxe);
		
		
		System.out.println(sb.reverse().toString());

	}

}
