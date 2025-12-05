import java.util.Scanner;

public class Task3{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);

		int secret = 11;
		double rate = 12.50;
		
		int num1;
		int num2;
		int newnum;
		
		String name;
		double hoursworked, wages;
		
		System.out.print(" Enter two numbers seperated by space:  ");
		
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println(" The value of Num1 = " + num1 + " and the value of Num2 = " + num2);
		
		newnum = ( num1 * 2) + num2;
		System.out.println(" newnum:  " + newnum);
		
		System.out.println(" newnum after adding SECRET: " + ( newnum + secret));
		System.out.print(" Enter your last name:  ");
		name = sc.nextLine();
		
		System.out.print(" Write any decimal between 0 and 70: ");
		hoursworked = sc.nextInt();
		
		wages = rate * hoursworked;
		
		System.out.println(" Name:  " + name);
		System.out.println(" Pay rate:  " + rate);
		System.out.println(" Hours worked:  " + hoursworked);
		System.out.println(" Salary: " + wages);
}
	}