package Assesment2_1Oct;

//readertask class implements runnable
class ReaderTask implements Runnable {

	// creating object of the library class
	private Library library;
	
	private String bookName;
	private boolean isBorrowing;

	// Constructor
	public ReaderTask(Library library, String bookName, boolean isBorrowing) {
		this.library = library;
		this.bookName = bookName;
		this.isBorrowing = isBorrowing;
	}

	// overridden run method
	@Override
	public synchronized void run() {
		// TODO Auto-generated method stub

		// if - borrow the book, else - return the book 
		if (isBorrowing) {
			try {
				library.borrowBook(bookName);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else {
			library.returnBook(bookName);
		}
	}

}
