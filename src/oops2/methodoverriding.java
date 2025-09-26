package oops2;
class Bank{
	public void RateofInterest() {
		System.out.println("Gen roi is 2-5%");
	}
}
class HDFCBank extends Bank{
	@Override
	public void RateofInterest() {
		System.out.println("roi is 5%");
	}
}
class SBIBank extends Bank{
	@Override
	public void RateofInterest() {
		System.out.println("Gen roi is 3%");
	}
}
public class methodoverriding {
	public static void main(String[] args) {
		Bank obj =new Bank();
		HDFCBank obj2 =new HDFCBank();
		SBIBank obj3 =new SBIBank();
		//
		obj.RateofInterest();
		obj2.RateofInterest();
		obj3.RateofInterest();
	}

}
