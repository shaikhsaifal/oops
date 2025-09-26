package oops;
//you have to search and understand what is run time and what is compile time in java?
//there are 2 types of constructors i.e. 1.Default and 2.Parameterized
class Car{
	int year;//data memebrs
	String make;//data memebrs
	String model;//data memebrs basically they are properties or say data members
	//parameterized
	Car(int caryear,String carmake,String carmodel){
		this.year =caryear;
		this.make =carmake;
		this.model =carmodel;
		System.out.println(this.year +" "+this.make+ " "+this.model);
		}
	//default
	Car(){
		System.out.println("Default constructor!");
		}
}
public class constructor {
	public static void main(String[] args) {
		Car c1 =new Car(2006,"Toyota","Corolla");
		Car c2 =new Car();
	}

}
