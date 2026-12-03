package oopspkg;

public class ExceptionHandling {

	public static void main(String[] args) {
		 try {
			 int a=10,b=0;
			 
			 int c=a/b;
			 System.out.println(c);
		 }
		 catch(Exception e) {
			 System.out.println(e.getMessage());
		 }
		 System.out.println("Hello");

		 try {
			 String s=null;
			 int sLength=-s.length();
			 System.out.println(sLength);
		 }
		 catch(NullPointerException e1)
		 {
			 System.out.println(e1.getMessage());
		 }
		 System.out.println("Hi");
		 int ar[]=new int [3];
		 ar[0]=10;
		 ar[1]=20;
		 ar[3]=30;
		 
		 
	}

}
