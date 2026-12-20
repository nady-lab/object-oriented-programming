package library;

public class LibraryMember {
	private String name;
	private int age;
	private String phoneNumber;
	private String address;
	private double membershipFee;
	
	public LibraryMember(String name, int age, String phoneNumber, String address, double membershipFee) {
		setName(name);
		setAge(age);
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.membershipFee = membershipFee;
	}
	
	public void printFee() {
		System.out.println("The membership fee is " + membershipFee);
	}
	
	public void setAge(int age) {
		if (age <= 0 || age >= 100) {
			System.out.println("Invalid age");
		} else {
			this.age = age;
		}
	}

	public int getAge() {
		return age;
	}
	
	public void setName(String name) {
	
		if (name == null || name.isBlank()) {
			System.out.println("Name can't be blank");
		} else {
			this.name = name;
		}
	}
	
	public double getMembershipFee() {
		return membershipFee;
	}
	
	@Override
	public String toString() {
		return "Library Member [name: " + name +  ", age: " + getAge() + ", phoneNumber: "
				+ phoneNumber + ", address: " + address +  ", membershipFee: " + getMembershipFee();
	}
	
	
	
}


