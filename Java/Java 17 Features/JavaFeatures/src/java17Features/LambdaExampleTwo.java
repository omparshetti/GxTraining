package java17Features;

//Effectively final and Mutable Local Variables

import java.io.*;

interface MyFunction {
	int func(int n);
}

class LambdaExampleTwo {

	public static void main(String[] args) {

		int number = 10;
		
		//here the values in the method cannot be used in the lambda function because lambda is the different function, it takes variable from the internal variables only. 
		MyFunction myLambda = (n) -> {
		
			int value = number + n;

//			 number++;
			return value;
		};
		
//		value++;

		System.out.println(myLambda.func(20));

	}
}
