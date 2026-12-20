package library;

public class StudentMember extends LibraryMember {

	private String course;
	
	public StudentMember(String name, int age, String phoneNumber, String address, double membershipFee, String course) {
		super(name, age, phoneNumber, address, membershipFee);
		this.course = course;
	}
	
	
	@Override
	public String toString() {
		return super.toString() + ", course: " + course + "]"; 
	}
}
  