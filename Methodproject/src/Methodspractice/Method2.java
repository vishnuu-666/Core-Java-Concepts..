//without return type and without parameteres,with instance methods
package Methodspractice;
import java.util.Scanner;

public class Method2 {
	void Addition () {
		int a =1;
		int b=2;
		System.out.println(" The addition value:"+(a+b));
		System.out.println("***************************");
	}
	void Subtraction () {
		int a =4;
		int b=8;
		System.out.println(" the subtraction value:"+(a-b));
		System.out.println("***************************");
	}
	void Multiplication () {
		int a =4;
		int b=8;
		System.out.println(" the multiplication value:"+(a*b));
		System.out.println("***************************");
	}
	void division () {
		int a =4;
		int b=8;
		System.out.println(" the division value:"+(a/b));
		System.out.println("***************************");

	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Method2 m=new Method2();
			
		m.Addition();
		m.Subtraction();
		m.Multiplication();
		m.division();

	}

}


