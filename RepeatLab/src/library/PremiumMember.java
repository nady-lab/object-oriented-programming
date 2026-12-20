package library;

public class PremiumMember extends LibraryMember implements MembershipBenefits{
	
	private String membershipLevel;
	
	public PremiumMember(String name, int age, String phoneNumber, String address, double membershipFee, String membershipLevel) {
		super(name, age, phoneNumber, address, membershipFee);
		this.membershipLevel = membershipLevel;
	}
	
	@Override
	public void displayBenefits() {
		System.out.println("Extended borrowing period");
		System.out.println("Priority book reservations");
		System.out.println("Access to exclusive library events");
	}
	
	@Override
	public void printFee() {
		double newFee = super.getMembershipFee() - (super.getMembershipFee() * 0.1);
		System.out.println("Discounted membership fee is: " + newFee);
	}
	
	@Override
	public String toString() {
		return super.toString() + ", membershipLevel: " + membershipLevel + "]";
	}
}
