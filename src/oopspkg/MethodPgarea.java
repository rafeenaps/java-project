package oopspkg;

public class MethodPgarea {
	
	//method without return type and without parameter
	
	public void rectangle()
	{
		int l=10,b=5;
		int a=l*b;
		System.out.println("rectangle area:"+a);
	}
	
	//method with return type and without parameters
	
	public double circle()
	{
		int r=5;
		double a=3.14*r*r;
		return a;
		
		
	}
	
	//method without return type and with parameters
	
	public void triangle(int b,int h)
	{
		double c=b*h*0.5;
		System.out.println("triangle area:"+c);
	}
	
	//method with return type and with parameters
	public int square(int a)
	
	{
		int c=a*a;
		return c;
	}

	public static void main(String[] args) {
		MethodPgarea ob=new MethodPgarea();
		
		ob.rectangle();
		
		System.out.println(ob.circle());
		
		ob.triangle(10,5);
		
		System.out.println(ob.square(5));
		

	}

}
