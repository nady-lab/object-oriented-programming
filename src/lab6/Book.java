package lab6;

public class Book extends LibraryItem implements Borrowable {
	private String author;
	private boolean borrowed;
	private String borrowerName;

	public Book(int id, String title, String author) {
		super(id, title);
		this.author = author;
		this.borrowed = false;
		this.borrowerName = "";
	}
	
	@Override
	public void borrow(String borrower) {
		if(!borrowed) {
			borrowed = true;
			borrowerName = borrower;
		} else {
			System.out.println("Borrowed");
		}
	}
	
	@Override
	public void giveBack() {
		if(borrowed) {
			borrowed = false;
			borrowerName = "";
		} else {
			System.out.println("Book is not borrowed");
		}
	}
	
	@Override
	public boolean isBorrowed() {
		return borrowed;
	}

	@Override
	public String toString() {
		return "Book [" + getId() + "] " + getTitle() + " by " + author + " (borrowed =" + borrowed + " borrowerName=" + borrowerName + ")";
	}
	
	@Override
	public String toDataString() {
		return "BOOK;" + getId() + ";" + getTitle() + ";" + author + ";" + borrowed + ";" + borrowerName;
	}
}
