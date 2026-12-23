package garbagecollector;

public class AnonymousObjectCreation {
	void display() {
		System.out.println("Display methood is excecuted");
	}
//	void show(){
//		System.out.println("show method is called");
//		
//	}
//it is a space

	public static void main(String[] args) {
		System.out.println("main method is started");
//		AnonymousObjectCreation A1=new AnonymousObjectCreation();
		new AnonymousObjectCreation().display();
//		new AnonymousObjectCreation().show();

		System.out.println("main metho is ended");

	}

}
