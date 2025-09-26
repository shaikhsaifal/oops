package oops;
//2. to invoke parent class method
class Hospital{
	void treats() {
		System.out.println("Hospital treats every patients!");

	}
}
class CancerHospital extends Hospital{
	void treats() {
		System.out.println("Hospital treats every cancer patients!");
		}
	void type() {
		System.out.println("Private cancer Hospital!");

	}
	void work() {
		super.treats();
		treats();
		type();
	}
}
public class superkeyword2 {
	public static void main(String[] args) {
		CancerHospital c1 =new CancerHospital();
		c1.work();
	}

}
