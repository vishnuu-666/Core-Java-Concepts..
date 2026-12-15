//with return type and without parameters,with instance methods

package Methodspractice;
import java.util.Scanner;

public class Method6 {
	Scanner sc=new Scanner(System.in);
	
	double getsal() {
		System.out.println("enter a value:");
		double a=sc.nextDouble();
		System.out.println("enter b value:");
		double b=sc.nextDouble();
		return a+b;

	}
	double getcommision() {
		System.out.println("enter a1 value:");
		double a1=sc.nextDouble();
		System.out.println("enter b1 value:");
		double b1=sc.nextDouble();
		return a1+b1;

	}
	double getincome() {
		System.out.println("enter a2 value:");
		double a2=sc.nextDouble();
		System.out.println("enter b2 value:");
		double b2=sc.nextDouble();
		return a2+b2;

	}
	double getrent() {
		System.out.println("enter a3 value:");
		double a3=sc.nextDouble();
		System.out.println("enter b3 value:");
		double b3=sc.nextDouble();
		return a3+b3;

	}
	public static void main(String[] args) {
		Method6 m=new Method6();
//		Scanner sc=new Scanner(System.in);
		double  add=m.getsal();
		System.out.println(add);
		
		double  add1=m.getcommision();
		System.out.println(add1);
		
		double  add2=m.getincome();
		System.out.println(add2);
		
		double  add3=m.getrent();
		System.out.println(add3);
		
		
		


	
}



}

