package oops;

interface car{
	public void start();
}

class Electriccar implements car{
	public void start() {
	System.out.println("Electric car starts!");
	}
}
class Dieselccar implements car{
	public void start() {
	System.out.println("Diesel car starts!");
	}
}
public class interfacejava {
	public static void main(String[] args) {
		car ev =new Electriccar(); //note here in starting we used the word car now you remeber what it means
		ev.start();
		
		car dielselCar =new Dieselccar();
		dielselCar.start();
		
	}

}
