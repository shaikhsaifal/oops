package oops;
interface a{
	public void print();
}
interface b{
	public void print();
}
class multi implements a,b{
	public void print() {
		System.out.println("This is the method written due to 2 interfaces");

	}
}
public class multi_inheritance2 {
	public static void main(String[] args) {
		multi obj =new multi(); //here were have not started with interface data type because we have 2 interfaces
		obj.print();
	}

}
