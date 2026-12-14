
//without return type with parameter 
package Methodspractice;
import java.util.Scanner;
public class Method4 {

	
	void Addition(int a,int b) {
			
			System.out.println("Addition is:"+(a+b));
			System.out.println("************************");
		}
	 void Subtraction(int a,int b) {
			
			System.out.println("subtarction  is:"+(a-b));
			System.out.println("************************");
		}
	 void Multiplication(int a,int b) {
		
		System.out.println("multiplication is:"+(a*b));
		System.out.println("************************");
	}
	void Division(int a,int b) {
		
		System.out.println("devision is:"+(a/b));
		System.out.println("************************");
	}
	
		public static void main (String[] args) {
			Scanner sc=new Scanner(System.in);
			Method4 m=new Method4();
			System.out.println("enter x value:");
			int x=sc.nextInt();
			System.out.println("enter y value:");
			int y=sc.nextInt();
			m.Addition(x,y);
			
			System.out.println("enter x1 value:");
			int x1=sc.nextInt();
			System.out.println("enter y1 value:");
			int y1=sc.nextInt();
			m.Subtraction(x1,y1);
			
			System.out.println("enter x2 value:");
			int x2=sc.nextInt();
			System.out.println("enter y2 value:");
			int y2=sc.nextInt();
			m.Multiplication(x2,y2);
			
			System.out.println("enter x3 value:");
			int x3=sc.nextInt();
			System.out.println("enter y3 value:");
			int y3=sc.nextInt();
			m.Division(x3,y3);
			
			

		
	}

}





//
//void Addition(int a,int b) {
//	
//	System.out.println("Addition is:"+(a+b));
//	System.out.println("************************");
//}
//void Subtraction(int a,int b) {
//	
//	System.out.println("subtarction  is:"+(a-b));
//	System.out.println("************************");
//}
//void Multiplication(int a,int b) {
//
//System.out.println("multiplication is:"+(a*b));
//System.out.println("************************");
//}
//void Division(int a,int b) {
//
//System.out.println("devision is:"+(a/b));
//System.out.println("************************");
//}
//
//public static void main (String[] args) {
//	Scanner sc=new Scanner(System.in);
//	Method4 m=new Method4();
//	
//	
//	m.Addition(2,8);
//	m.Subtraction(4,5);
//	m.Multiplication(5,7);
//	m.Division(9,3);

