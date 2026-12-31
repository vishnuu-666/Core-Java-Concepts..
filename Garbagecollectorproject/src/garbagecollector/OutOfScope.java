package garbagecollector;

public class OutOfScope {
	static {
		System.out.println("static method is called");
//		OutOfScope s1=new OutOfScope();
		
	}
	{
		System.out.println("instance method is called");
//		OutOfScope s1=new OutOfScope();
	}
	

	public static void main(String[] args) { 
		System.out.println("main method is started"); 
		{
			OutOfScope s=new OutOfScope();
		}
		System.out.println("main method is ended");

	}

}





//	public static void main(String[] args) {
//		{
//			int a=7;
//			System.out.println(a);
//		}
//		System.out.println(a);
//	
//
//
//}
//