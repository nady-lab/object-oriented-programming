package lab6;

public interface Borrowable {
	void borrow(String borrower);
	void giveBack();
	boolean isBorrowed();
}
