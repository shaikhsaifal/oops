package oops;
class ha{
	void print() {
		System.out.println("class a method!");

	}
}
class hb extends ha{
	void printb() {
		System.out.println("class b method!");

	}
}
class hc extends ha{
	void printc() {
		System.out.println("class c method!");

	}
}
public class hiererchialinheritance {
	public static void main(String[] args) {
		hc objc =new hc();
		hb objb =new hb();
		
		objc.print();
		objb.print();
		
	}

}
