package oopspkg;
class Animal{
	public void eat() {
		System.out.println("Eat Method");
	}
	public void sleep() {
		System.out.println("Sleep Method");
	}
}
class Lion extends Animal{
	public void lionMethod()
	{
		System.out.println("Lion properties");
	}
}
class Tiger extends Animal{
	public void tigerMethod()
	{
		System.out.println("Tiger Properties");
	}
}
public class HierarchialPg {
	
	

	public static void main(String[] args) {
		Lion ob =new Lion ();
		ob.eat();
		ob.lionMethod();
		
		Tiger ob1=new Tiger();
		ob1.eat();
		ob1.tigerMethod();
				
		
		

	}

}
