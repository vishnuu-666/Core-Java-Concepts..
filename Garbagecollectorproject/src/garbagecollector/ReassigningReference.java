package garbagecollector;

public class ReassigningReference {
		int value;
		String name;
		float decimal;

		public static void main(String[] args) {
			ReassigningReference n1=new  ReassigningReference();
			ReassigningReference n2=new  ReassigningReference();
			ReassigningReference n3=new  ReassigningReference();
			n1=n2;
			n2=n3;
			
			n1.value=80;
			n2.name="vishnu";
			n3.decimal=53.5f;
			System.out.println(n2.value);
			System.out.println(n2.name);
			System.out.println(n2.decimal);
			

		}


	
}
