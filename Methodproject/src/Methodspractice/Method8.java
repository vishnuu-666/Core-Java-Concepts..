package Methodspractice;

import java.util.Scanner;



public class Method8 {
	double getsal(double a,double b) {
		return a+b;
	}
	double rentsal(double a,double b) {
	return a-b;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Method8 m=new Method8();
		System.out.println("enter a1 value:");
		double a1=sc.nextDouble();
		System.out.println("enter b1 value:");
		double b1=sc.nextDouble();
		double sal=m.getsal(a1,b1);
		System.out.println("the get salary is :"+ sal);
		System.out.println("**************************");
		
		System.out.println("enter a1 value:");
		double a2=sc.nextDouble();
		System.out.println("enter b2 value:");
		double b2=sc.nextDouble();
		double rent=m.rentsal(a2, b2);
		System.out.println("rentsal value is :"+rent);
		
		
		
		
		
		

	}

}
