
//The Class should have three overloaded methods named add that perform addition based on the number and type of parameters provided. add(int a, int b) - Adds two integer, add(double c, double d) - Adds two double values, add(int e, double f) - Adds an integer and a double.

package Sep_11;

public class question00 {
	
	public static void main(String[] args) {
		
//		add(2,5);
//		add(2.5,5.5);
//		add(2,5,5);
		
		
		Add obj1=new Add();
		System.out.println(obj1.add(10, 20));
		System.out.println(obj1.add(10.98d, 20.5d));
		System.out.println(obj1.add(10, 20.7d));
	}



}
