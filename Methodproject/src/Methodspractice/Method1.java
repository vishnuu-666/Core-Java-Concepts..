//with no return type with no parameters,with static methods

package Methodspractice;
import java.util.Scanner;
class Method1 {
	static void Addition() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a val:");
		int a=sc.nextInt();
		System.out.println("enter b val:");
		int b=sc.nextInt();
		System.out.println("Addition is:"+(a+b));
		System.out.println("*******************************************");
		
	}
	
	static void Subtraction() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a val:");
		int c=sc.nextInt();
		System.out.println("enter b val:");
		int d=sc.nextInt();
		System.out.println("Subtaction is:"+(c-d));
		System.out.println("*******************************************");

	
		
	}

	public static void main(String[] args) {
		
		
		Addition();
	
		Subtraction();
		

	}

}
