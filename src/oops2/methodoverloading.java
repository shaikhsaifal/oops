package oops2;

// conditions for method overloading:
//1.same name but different args
//1.same name but different no of args
//1.same name but different data type input

public class methodoverloading {
	
	public static int sum(int a,int b) {
		return (a+b);
	}
	public static int sum(int c,int a,int b) {
		return (a+b+c);
	}
	public static String sum(String c,String a,String b) {
		return (a+b+c);
	}
	public static void main(String[] args) {
		int r =sum(1,2);
		System.out.println(r);
		//
		int a =sum(1,2,4);
		System.out.println(a);
		//
		String s =sum("1","2","4");
		System.out.println(s);
	}
}
