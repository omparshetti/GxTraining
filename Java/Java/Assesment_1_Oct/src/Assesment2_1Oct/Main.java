/*
Question 2:  You are tasked with implementing a Library System where multiple readers (threads) 
can borrow or return books concurrently. The library has a limited number of books, 
so if all copies of a book are borrowed, the reader must wait until a copy is returned before they can borrow it.

Scenario:

The library has a limited number of copies of each book.
Multiple readers (threads) can borrow or return books at the same time, 
but a reader can only borrow a book if at least one copy is available.
If no copies are available, the reader must wait until another reader returns a copy.
Ensure thread safety when accessing or modifying the available copies of books.
After all readers have finished their operations, display the final count of available copies for each book.

Steps to Implement:

Library Class:
Maintain a list of books with their available copy count.
Use synchronized methods or blocks to manage the borrowing and returning of books.
If a reader attempts to borrow a book that has no available copies, make them wait until a copy is returned.
 
ReaderTask Class:
Simulate a reader who either borrows or returns a book.
Implement Runnable so that each reader runs in its own thread.

Main Class:
Create multiple reader threads.
Have some threads borrow books and others return books.
Wait for all threads to finish and then display the final count of available books.
*/

package Assesment2_1Oct;

import java.util.HashMap;
import java.util.Map;

//main class
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// creating map to store the books and its quantity
		Map<String, Integer> Books = new HashMap<String, Integer>();
		Books.put("One Piece", 5);
		Books.put("Demon Slayer", 2);
		Books.put("DeathNote", 3);
		Books.put("Tokyo Revengers", 0);
		Books.put("AOT", 1);

		// object of library
		Library booksInLibrary = new Library(Books);
		
		// creating the thread array to store the threads
		Thread[] readers = new Thread[6];
        readers[0] = new Thread(new ReaderTask(booksInLibrary, "One Piece", true), "Reader1");
        readers[1] = new Thread(new ReaderTask(booksInLibrary, "Demon Slayer", true), "Reader2");
        readers[2] = new Thread(new ReaderTask(booksInLibrary, "DeathNote", true), "Reader3");
        readers[3] = new Thread(new ReaderTask(booksInLibrary, "AOT", false), "Reader4");
        readers[4] = new Thread(new ReaderTask(booksInLibrary, "Tokyo Revengers", false), "Reader5");
        readers[5] = new Thread(new ReaderTask(booksInLibrary, "Demon Slayer", true), "Reader6");

        // starting all threads
        for (Thread reader : readers) {
            reader.start();
        }

        for (Thread reader : readers) {
            try {
				reader.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }

        // display books along with its quantity
        booksInLibrary.displayBooks();

	}

}
