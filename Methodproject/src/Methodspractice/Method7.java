//with return type and with parameters,with static methods


package Methodspractice;
import java.util.Scanner;

public class Method7 {
	static int  getsal(int a,int b) {
		Scanner sc=new Scanner(System.in);
		return a+b;
	}
	static int  getrent(int c,int d) {
		return c+d;
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a1 value:");
		int a1=sc.nextInt();
		System.out.println("enter b1 value:");
		int b1=sc.nextInt();
		int sa=getsal(a1,b1);
		System.out.println("getsal value is:"+sa);
		System.out.println("**************************");
		System.out.println("enter c1 value:");
		int c1=sc.nextInt();
		System.out.println("enter d1 value:");
		int d1=sc.nextInt();
		int rent=getrent(c1,d1);
		System.out.println("rent salary is :"+rent);



	}

}
