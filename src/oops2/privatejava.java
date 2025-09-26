package oops2;
class Surgeon{
	private String name;
	private String hospitalName;
	void print() {
		System.out.println(name);
		System.out.println(hospitalName);
	}
	Surgeon(String name,String hname){
		this.name =name;
		this.hospitalName =hname;
	}
}
public class privatejava {
	public static void main(String[] args) {
		//sur.name ="DR Ram;
		//sur.name ="CD Hospita();" so this 2 lines would not work since the data members are private
		Surgeon sur =new Surgeon("DR Ram","CD Hosptial");
		sur.print();
	}

}
