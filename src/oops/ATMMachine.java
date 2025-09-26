package oops;

import java.util.Scanner;

class ATM {
	int pin =3567;
	float Balance =1000;
	
	ATM(int enteredpin){
		this.pin =enteredpin;
		if (enteredpin == pin) {
			menu();
		}
		else {
			System.out.println("Enter a valid pin!");
			}
	}
	
//	public void checkpin() {
//		System.out.println("Enter your pin:");
//		Scanner sc =new Scanner(System.in);
//		int enteredpin =sc.nextInt();
//		
//		if (enteredpin ==pin) {
//			menu();
//		}
//		else {
//			System.out.println("Enter a valid pin!");
//			}
//		}
	public void menu() {
		System.out.println("Enter a choice:");
		System.out.println("1.Check Balance");
		System.out.println("2.Withdraw money");
		System.out.println("3.Deposit Money");
		System.out.println("4.Exit");
		
		Scanner sc =new Scanner(System.in);
		int opt =sc.nextInt();
		
		if (opt ==1) {
			checkbalance();
		}
		else if(opt ==2) {
			withdrawmoney();
		}
		else if(opt ==3) {
			depositmoney();
		}
		else if(opt ==4) {
			return;
		}
		else {
			System.out.println("Enter a valid choice!");
			}
	}
	public void checkbalance() {
		System.out.println("Balance:"+Balance);
		}
	public void withdrawmoney() {
		Scanner sc =new Scanner(System.in);
		float amt =sc.nextFloat();
		if (amt>Balance) {
			System.out.println("Insufficient balance!");
			}
		else {
			Balance =Balance-amt;
			System.out.println("Amount withdrawn successfully!");

		}
		menu();
	}
	public void depositmoney() {
		System.out.println("Enter the amout to deposit:");
		Scanner sc =new Scanner(System.in);
		float money =sc.nextFloat();
		Balance =Balance+ money;
		System.out.println("Amount deposited successfully!");
		}

}
public class ATMMachine {
	public static void main(String[] args) {
		ATM obj1 =new ATM(3567);
//		obj1.checkpin();
	}

}
