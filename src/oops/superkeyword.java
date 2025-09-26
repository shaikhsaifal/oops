package oops;
//there are 3 uses of super keyword:1. to invoke parent class variable
class Doctor{
	String address ="Amber Tower";
}
class Cardiologist extends Doctor{
	String address= "Juhapura";
	
	void printaddress() {
		System.out.println(address);
		System.out.println(super.address);//this will print address of parent class
	}
}
public class superkeyword {
	public static void main(String[] args) {
		Cardiologist dr =new Cardiologist();
		dr.printaddress();
	}

}
