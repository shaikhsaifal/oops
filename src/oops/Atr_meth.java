package oops;

//class Student{
//	final String name ="zayn";
//	int age;
//	String Schoolname;
//}
class Dog{
	int License_id;
	String name;
	//methods:
	public void eats() {
		System.out.println(name +"eats");

	}
}

public class Atr_meth {
	public static void main(String[] args) {
//		System.out.println("Hello");
//		Student std1= new Student();
//		std1.Schoolname ="Ankur";
//		std1.age =19;
//		System.out.println(std1.name+ std1.age +std1.Schoolname);
//		std1.name ="ZaynSaifal";
//		System.out.println(std1.name);
		Dog bruno =new Dog();
		bruno.name ="Bruno";
		bruno.eats();
		}
		

}
