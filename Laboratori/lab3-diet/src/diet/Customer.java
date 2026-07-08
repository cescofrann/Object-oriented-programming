package diet;


public class Customer implements Comparable<Customer>{
	private String firstName, lastName, email, phone;
	
	
	public Customer(String firstName, String lastName, String email, String phone) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phone = phone;
	}


	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public void SetEmail(String email) {
		this.email = email;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}


	@Override
	public String toString() {
		return firstName + " " + lastName;
	}


	@Override
	public int compareTo(Customer o) {
		int cmp = this.lastName.compareTo(o.getLastName());
		if(cmp==0) return this.firstName.compareTo(o.getFirstName());
		return cmp;
	}

	
}
