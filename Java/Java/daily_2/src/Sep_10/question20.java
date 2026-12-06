
// 20.	Write a Java program to guess the number given by the player using String and Array 
//		Generate the Number to Guess:

package Sep_10;

import java.util.*;

public class question20 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int random = 65;

		System.out.println("Guess the Number : ");

		int guess = sc.nextInt();

		if (guess == random) {
			System.out.println("Congratulation! Your Guess is Correct");
		} 
		else {
			while (guess != random) {
				if (guess >= 60 && guess <= 70) {
					System.out.println("You are Close");
				} 
				else if (guess > 40 && guess < 60) {
					System.out.println("You entered Low number");
				}
				else if(guess <= 40) {
					System.out.println("You have gone too low");
				}
				else if(guess > 70 && guess <= 100) {
					System.out.println("You entered High Number");
				}
				else {
					System.out.println("You have gone too Hign");
				}

					guess = sc.nextInt();
			}
			System.out.println("Your Guess is Correct");
		}

	}

}
