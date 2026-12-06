
//  7.	Write a Java method to count the occurrences of a given character “a” in a string “LaunchPad”

package Sep_10;

public class question7 {

	public static void main(String[] args) {

		String occurance = "LaunchPad";
		int count = 0;

		for (int i = 0; i < occurance.length(); i++) {
			if (occurance.charAt(i) == 'a') {
				count++;
			}
		}
		System.out.println("Number of times \"a\" occured : " + count);

	}

}
