package oops2;
class MadrasaStudent{
	private String name;
	private int roll_no;
	
	public void setdetails(String name,int roll) {
		this.name =name;
		this.roll_no =roll;
	}
	public void getdetails() {
		System.out.println(name);
		System.out.println(roll_no);
	}
}
public class encapsulation {
	public static void main(String[] args) {
		MadrasaStudent zayn =new MadrasaStudent();
		zayn.setdetails("zayn",22);
		zayn.getdetails();
	}

}
