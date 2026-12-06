package Sep_13;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

abstract class MediaItem{
	public String title[]= {"Media1","Media2","Media3"};
	public String author[] = {"Author1","Author2","Author3"};
	public String[] publicationDate ={"27/12/2019", "26/02/2003", "11/10/2011"};
	
	abstract void getDetails(); 
	abstract void calculateLateFee(long noOfDays);
}

interface Borrowable{
	void borrow(String string);
	void returnItem(String returnBook);
}

// Concrete class
class Book extends MediaItem implements Borrowable{
	
	public int[] isBookNumber= {1,2,3};
//	private String bookToBorrow;
	
	//------------ borrow 
	@Override
	public void borrow(String bookToBorrow) {
		int count = 0;
		for(int i=0; i<title.length; i++) {
			if(bookToBorrow.equals(title[i])) {
				count = 1;
				System.out.println("You borrowed " + bookToBorrow);
			}
		}
		if(count==0) {
			System.out.println("book not found");
		}
	}

	//--------------return
	@Override
	public void returnItem(String returnBook) {
		Scanner sc = new Scanner(System.in);
		
		int count = 0;
		for(int i=0; i<title.length;i++) {
			if(returnBook.equals(title[i])) {
				count = 1;
				
				// calculating the no. of days the customer buyed the book by the use f DateTimeFormatter module
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				
				System.out.println("Enter the date you have borrowed the book (dd-MM-yyyy): ");
				String dateOfBorrow = sc.nextLine();
				LocalDate firstDate = LocalDate.parse(dateOfBorrow, formatter);
				
				System.out.println("Enter the date of return (dd-MM-yyyy) : "); 
				String dateOfReturn = sc.nextLine();
				LocalDate returndate = LocalDate.parse(dateOfReturn, formatter);
				
				long noOfDays = ChronoUnit.DAYS.between(firstDate, returndate);
				
				System.out.println("You have borrowed this book for " + noOfDays + " days");
				
				if(noOfDays>7) {
					calculateLateFee(noOfDays);
					
				}
				else {
					System.out.println("Thank you for returning the book in time 👍");
				}
			}
		}
		
		if(count == 0) {
			System.out.println("Book you want to return is not in the records, Please Check your book!");
		}	
	}

	@Override
	void getDetails() {
		System.out.println("Here are some available Books we have - ");
		for(int i=0; i<title.length; i++) {
			System.out.print("Title : "+ title[i] + ", " + " Author : " + author[i] + ", " + " Publication Date : " + publicationDate[i] + ", " + " Book Number : " + isBookNumber[i] + "\n");
		}
	}

	@Override
	void calculateLateFee(long noOfDays) {
		
		long calculateLateFee = (noOfDays*10);
		System.out.println("Your late fee for " + noOfDays + "days (10 Rupee/Day) is : " + calculateLateFee);
		
	}

}

//Concrete class
class Magazine extends MediaItem implements Borrowable{
	
	public int[] isBookNumber= {1,2,3};
//	private String bookToBorrow;
	
	//------------ borrow 
	@Override
	public void borrow(String magazineToBorrow) {
		int count = 0;
		for(int i=0; i<title.length; i++) {
			if(magazineToBorrow.equals(title[i])) {
				count = 1;
				System.out.println("You borrowed " + magazineToBorrow);
			}
		}
		if(count==0) {
			System.out.println("Magazine not found");
		}
	}

	//--------------return
	@Override
	public void returnItem(String returnMagazine) {
		Scanner sc = new Scanner(System.in);
		
		int count = 0;
		for(int i=0; i<title.length;i++) {
			if(returnMagazine.equals(title[i])) {
				count = 1;
				
				// calculating the no. of days the customer buyed the book by the use f DateTimeFormatter module
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
				
				System.out.println("Enter the date you have borrowed the book (dd-MM-yyyy): ");
				String dateOfBorrow = sc.nextLine();
				LocalDate firstDate = LocalDate.parse(dateOfBorrow, formatter);
				
				System.out.println("Enter the date of return (dd-MM-yyyy) : ");
				String dateOfReturn = sc.nextLine();
				LocalDate returndate = LocalDate.parse(dateOfReturn, formatter);
				
				long noOfDays = ChronoUnit.DAYS.between(firstDate, returndate);
				
				System.out.println("You have borrowed this Magazine for " + noOfDays + " days");
				
				if(noOfDays>7) {
					calculateLateFee(noOfDays);
					
				}
				else {
					System.out.println("Thank you for returning the Magazine in time 👍");
				}
			}
		}
		
		if(count == 0) {
			System.out.println("Magazine you want to return is not in the records, Please Check your Magazine!");
		}	
	}

	@Override
	void getDetails() {
		System.out.println("Here are some available Magazines we have - ");
		for(int i=0; i<title.length; i++) {
			System.out.print("Title : "+ title[i] + ", " + " Author : " + author[i] + ", " + " Publication Date : " + publicationDate[i] + ", " + " Book Number : " + isBookNumber[i] + "\n");
		}
	}

	@Override
	void calculateLateFee(long noOfDays) {
		
		long calculateLateFee = (noOfDays*10);
		System.out.println("Your late fee for " + noOfDays + "days (10 Rupee/Day) is : " + calculateLateFee);
		
	}

}


public class Question1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to our Library!");
		
		System.out.println("Which type of Media you Want? \n1.Book \n2.Magazine \n3.DVD");
		int choice = sc.nextInt();
		
		switch(choice) {
			case 1: 
				wantBooks();
				break;
			case 2: 
				wantMagazine();
				break;
			case 3: break;
			default:
				System.out.println("Please enter valid input");
		}
		
		
	}

	public static void wantBooks() {
		Scanner sc = new Scanner(System.in);
		// object of Book class by the parent class MediaItem
				MediaItem book = new Book();
				book.getDetails();	// for seeing the details
				Borrowable returnBookBlock = new Book();
				
				Borrowable bookBorrow = new Book();
				
				System.out.println("1.Borrow Books \n2.Return Books");
				int choice2 = sc.nextInt();
				switch(choice2) {
					case 1:
						
						do {
//						 for borrowing the books
						
						System.out.println("Enter the book to borrow (Enter book Title) : " );
						String bookToBorrow = sc.next(); // takes input as a String to book
						
						// creating object of the Book class by the Parent Borrowable 
						
						bookBorrow.borrow(bookToBorrow);
						
						System.out.println("Do you want to buy another book? \n1.Yes 2.No");
						int choice3 = sc.nextInt();
						if(choice3==2) {
							break;
						}
						}while(true);
						break;
						
					case 2:
						// to return the book
						System.out.println("Enter the book to return : ");
						String returnBook = sc.next(); // takes the input to return the books
						
						// calling the returnItem function by passing the arguments
						
						returnBookBlock.returnItem(returnBook);
						
						break;
				
					default : System.out.println("Enter the Valid Choice!");
				}			
		
	}
	
	public static void wantMagazine() {
		Scanner sc = new Scanner(System.in);
		// object of Book class by the parent class MediaItem
				MediaItem magazine = new Book();
				magazine.getDetails();	// for seeing the details
				Borrowable returnMagazineBlock = new Magazine();
				
				Borrowable magazineBorrow = new Magazine();
				
				System.out.println("1.Borrow Magazine \n2.Return Magazine");
				int choice2 = sc.nextInt();
				switch(choice2) {
					case 1:
						
						do {
//						 for borrowing the books
						
						System.out.println("Enter the Magazine to borrow (Enter Magazine Title) : " );
						String magazineToBorrow = sc.next(); // takes input as a String to book
						
						// creating object of the Book class by the Parent Borrowable 
						
						magazineBorrow.borrow(magazineToBorrow);
						
						System.out.println("Do you want to buy another Magazine? \n1.Yes 2.No");
						int choice3 = sc.nextInt();
						if(choice3==2) {
							break;
						}
						}while(true);
						break;
						
					case 2:
						// to return the book
						System.out.println("Enter the Magazine to return : ");
						String returnMagazine = sc.next(); // takes the input to return the books
						
						// calling the returnItem function by passing the arguments
						
						returnMagazineBlock.returnItem(returnMagazine);
						
						break;
				
					default : System.out.println("Enter the Valid Choice!");
				}			
		
	}
	
}

