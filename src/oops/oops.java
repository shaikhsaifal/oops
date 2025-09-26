package oops;

public class oops {
	
	String name;
	int roll_no;
	
	public void printdata() {
		System.out.println(name);
		System.out.println(roll_no);
	}
    public static void main(String[] args) {
    	
    	oops Student1 =new oops();
    	
    	Student1.name="Saifal";
    	Student1.roll_no=45;
    	
    	Student1.printdata();
}
    
}
