
// 8.	Write a Java method to remove whitespaces in the String " Java Programming "

package Sep_10;

public class question8 {

	public static void main(String[] args) {

		String removeSpace = " Java Programming ";

		removeSpace = removeSpace.replaceAll(" ", "");

		System.out.println(removeSpace);

	}

}
