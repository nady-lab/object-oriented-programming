package library;

public class MainApp {

	public static void main(String[] args) {
		
		StudentMember sm = new StudentMember("Mary Murphy", 20, "0123456789", "Dublin", 50.00, "Computer Science");
		PremiumMember pm = new PremiumMember("John Kelly", 35, "0861234567", "Meath", 100, "Gold");
	
		System.out.println(sm.toString());
		System.out.println(pm.toString());
		
		sm.printFee();
		pm.printFee();
		
		pm.displayBenefits();
	}
}
