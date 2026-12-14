//without returntype and with parameters,with static methods
package Methodspractice;
import java.util.Scanner;

public class Method3 {
	static void Addition(int a,int b) {
		
		System.out.println("Addition is:"+(a+b));
		System.out.println("************************");
	}
static void Subtraction(int a,int b) {
		
		System.out.println("subtarction  is:"+(a-b));
		System.out.println("************************");
	}
static void Multiplication(int a,int b) {
	
	System.out.println("multiplication is:"+(a*b));
	System.out.println("************************");
}
static void Division(int a,int b) {
	
	System.out.println("devision is:"+(a/b));
	System.out.println("************************");
}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter x value:");
		int x=sc.nextInt();
		System.out.println("enter y value:");
		int y=sc.nextInt();
		Addition(x,y);
		
		System.out.println("enter x value:");
		int x1=sc.nextInt();
		System.out.println("enter y value:");
		int y1=sc.nextInt();
		Subtraction(x1,y1);
		
		System.out.println("enter x value:");
		int x2=sc.nextInt();
		System.out.println("enter y value:");
		int y2=sc.nextInt();
		Multiplication(x2,y2);
		
		System.out.println("enter x value:");
		int x3=sc.nextInt();
		System.out.println("enter y value:");
		int y3=sc.nextInt();
		Division(x3,y3);
		
	

	}

}



//package Methodspractice;
//import java.util.Scanenr;
//
//public class Method3 {
//	static void Addition(int a,int b) {
//		
//		System.out.println("Addition is:"+(a+b));
//		System.out.println("************************");
//	}
//static void Subtraction(int a,int b) {
//		
//		System.out.println("subtarction  is:"+(a-b));
//		System.out.println("************************");
//	}
//static void Multiplication(int a,int b) {
//	
//	System.out.println("multiplication is:"+(a*b));
//	System.out.println("************************");
//}
//static void Division(int a,int b) {
//	
//	System.out.println("devision is:"+(a/b));
//	System.out.println("************************");
//}
//
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		
//		
//		Addition(2,3);
//		Subtraction(4,5);
//		Multiplication(5,7);
//		Division(9,3);
//		
//	
//
//	}
//
//}
