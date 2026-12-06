package java17Features;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class October_21 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

//		System.out.println("Enter your birthdate : ");
//		String birthDate = sc.next();

//		DateTimeFormatter dateTime = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		System.out.println("Enter Date, Month, Year : ");
		int date = sc.nextInt();
		int month = sc.nextInt();
		int year = sc.nextInt();

		System.out.println();
		LocalDate birthDate = LocalDate.of(year, month, date);

		LocalDate local = LocalDate.now();

		Period age = Period.between(local, birthDate);

		System.out.println("Age = " + age);
		
//		System.out.println(LocalTime.now());
		
		LocalTime time = LocalTime.of(9, 28, 30);
		LocalTime currentTime = LocalTime.now();
		
		
		Duration duration = Duration.between(time, currentTime);
		long hours = duration.toHours();
		long minutes = duration.toMinutes();
		long seconds = duration.toSeconds();
		
		System.out.println("Total Hours : " + hours + ", Total Minutes : " + minutes + ", Total Seconds : " + seconds);
		

	}

}
