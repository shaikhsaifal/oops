package oops2;
//polymorphism is nothing but the implementation of method overloading and overriding.
class overloadingDemo{
	void sum(int a,int b) {
		System.out.println(a+b);
	}
	void sum(int a,int b,int c) {
		System.out.println(a+b+c);
	}
	void sum(String a,String b) {
		System.out.println(a+b);
	}
}
class School{
	void name() {
		System.out.println("A School from Ahmedabad!");
	}
}
class LFSchool extends School{
	@Override
	void name() {
		System.out.println("Little Flower School from Ahmedabad!");
	}
}
public class polymorphism {
	public static void main(String[] args) {
		overloadingDemo obj =new overloadingDemo();
		obj.sum(1,2);
		obj.sum(1,2,4);
		obj.sum("2","4");
		//
		School objs =new School();
		objs.name();
		//
		LFSchool school =new LFSchool();
		school.name();
		
	}

}
