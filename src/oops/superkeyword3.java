package oops;
//to invoke parent class constructor
class Ankur{
	Ankur(){
		System.out.println("Lovely School!");
		}
}
class Gu extends Ankur{
	 Gu() {
		super();//note this
		System.out.println("Liberal college!");

	}
}
public class superkeyword3 {
	public static void main(String[] args) {
		Gu college=new Gu();
	}

}
