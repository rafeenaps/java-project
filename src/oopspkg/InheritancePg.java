package oopspkg;
//single level inheritance

	class parent{
		int age;
		
		public void famName()
		{
			System.out.println("Family Name");
		}
	}
	class Child extends parent{
		public void insta()
		{
			System.out.println("insta profile");
		}
	}
public class InheritancePg {
	public static void main(String[] args) {
		Child ob=new Child();
		ob.insta();
		ob.famName();
	}
		

}



