package garbagecollector;

public class Nullifying {
	int value;
	String name;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("final method is called");
		
	}

	public static void main(String[] args) {
		Nullifying n=new Nullifying();
		n=null;
//		n.value=80;
//		n.name="vishnu";
//		System.out.println(n.value);
//		System.out.println(n.name);
		System.gc();
	
		

	}

}
