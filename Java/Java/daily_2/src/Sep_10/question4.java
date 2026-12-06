
// 4.	Write a Java method to remove duplicate characters from a string “Microsoft Word”

package Sep_10;

public class question4 {

	public static void main(String[] args) {
		
        String myString = "Microsoft Word";
        String ans = "";
        
        for (int i = 0; i < myString.length(); i++) {
            boolean duplicate  = false;
            for (int j = 0; j < ans.length(); j++) {
                if (myString.charAt(i) == ans.charAt(j)) {
                    duplicate = true;
                    break;
                }
            }
            if (duplicate  == false) {
                ans = ans.concat(String.valueOf(myString.charAt(i)));
            }
        }
        System.out.println(ans);
       
    }

}
