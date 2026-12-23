package garbagecollector;

public class Garbagevisibility {
	int id;
	String name;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("final method is called");
		
	}

	public static void main(String[] args) {
		System.out.println("main method is started");
		Garbagevisibility g1=new Garbagevisibility();
		System.out.println(g1);
		Garbagevisibility g2=new Garbagevisibility();
		System.out.println(g2);
		Garbagevisibility g3=new Garbagevisibility();
		System.out.println(g3);
		g1=null;
		g2=null;
		System.gc();
		System.out.println("main meethd is ended");
		
	

	}

}
