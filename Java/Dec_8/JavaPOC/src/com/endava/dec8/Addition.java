package com.endava.dec8;

import java.util.Scanner;

public class Addition {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int number1 = sc.nextInt();
		int number2 = sc.nextInt();
		int number3 = sc.nextInt();
		
		String num1String = Integer.toString(number1);
		String num2String = Integer.toString(number2);
		String num3String = Integer.toString(number3);
		
		
		if(num1String == null){
			num1String = "100";
			number1 =Integer.parseInt(num1String);
		}
		
		if(num2String == null){
			num2String = "100";
			number2 =Integer.parseInt(num2String);
		}
		
		if(num3String == null){
			num3String = "100";
			number3 =Integer.parseInt(num3String);
		}
		
		int sum = number1 + number2 + number3;
		
		System.out.println(sum);
		
	}

}
