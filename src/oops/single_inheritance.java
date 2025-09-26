package oops;
class Employee{
	void salary(){
	System.out.println("Salary = 70k");
	}
}
class hr extends Employee{
	void salary() {
	System.out.println("Bonus = 20k");
	}
}
public class single_inheritance {
	public static void main(String[] args) {
		hr hr1 =new hr();
		hr1.salary();//now i will get the output of child class now to access of parent class change name of the method or do something else
		
	}

}
