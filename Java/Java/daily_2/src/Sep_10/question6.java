
// 6.	Write a Java method to print all permutations of a string “SQL”

package Sep_10;

public class question6 {

	public static void main(String[] args) {
		
		String sql = "SQL";
//		char[] sqlArr = sql.toCharArray();
		
		String result = "";
		Permutaion(sql,result);

				
	}

	static void Permutaion(String sql, String result) {
		if(sql.length()==0) {
			
			System.out.println(result);
		}
		
		for(int i=0; i<sql.length(); i++) {
		char a = sql.charAt(i); 
//		result += a;
		String ans = sql.substring(0,i) + sql.substring(i+1);
		Permutaion(ans,result+a);
		}
		
	}

}
