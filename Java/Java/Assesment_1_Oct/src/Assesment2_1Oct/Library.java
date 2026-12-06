package Assesment2_1Oct;

import java.util.HashMap;
import java.util.Map;

//Library Class
class Library {
	// map of books in the library
	private final Map<String, Integer> books;

	// constructor
	public Library(Map<String, Integer> books) {
		this.books = new HashMap<String, Integer>(books);
		// TODO Auto-generated constructor stub

	}

	// synchronized borrow book method
	public synchronized void borrowBook(String bookName) throws InterruptedException {
		while (books.getOrDefault(bookName, 0) == 0) {
			// wait if the book is not available
				wait();
		}
			
		// reduce the count of the book when it is borrowed
			books.put(bookName, books.get(bookName) - 1);
			System.out.println(Thread.currentThread().getName() + " borrowed book " + bookName);

	}

	// return book 
	public synchronized void returnBook(String bookName) {
		
		// increasing the count of the book when it is returned
		books.put(bookName, books.getOrDefault(bookName, 0) + 1);
		System.out.println(Thread.currentThread().getName() + " returned book " + bookName);
		
		// notifying all that book is available now
		notifyAll();
	}

	// display books method
	public synchronized void displayBooks() {

		System.out.println("Final count of available books: " + books);
	}

}
