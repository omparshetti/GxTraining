
// 4.	Write a Java program to demonstrate a member inner class,Static class.

package Sep_11;

public class question4 {

		// Inner Class -
		class InnerClass {

			void method() {
				System.out.println("This is Inner Class");
			}
		}

		// Static Class -
		static class StaticClass {
			
			void method() {
				System.out.println("This is Static Class");
			}
		}

		
	public static void main(String[] args) {
		
		question4 outside = new question4();
		
		// creating instance of the inner class -
		question4.InnerClass inner = outside.new InnerClass();
		inner.method();
		
		// creating instance of the Static class -
		question4.StaticClass staticClass = new question4.StaticClass();
		staticClass.method();
		
	}

}
