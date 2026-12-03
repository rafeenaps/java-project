package oopspkg;

public class MethodPg {
	//method without return type and without parameters
	
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
		
	}
	//method with return type and without parameters
	
	public int sub()
	{
		int a=20, b=10;
		int c=a-b;
		return c;
	}

	
	//method without return type and with parameters
	
    public void mul (int a,int b)
    {
    	int c=a*b;
    	System.out.println(c);
    }
    
    //method with return type and with parameters
    
    public int div(int a,int b)
    {
    	int c=a/b;
    	return c;
    }
	
	public static void main(String[] args) {
		MethodPg ob=new MethodPg();
		ob.add();
//    int marks=ob.sub();//10
//    System.out.println(marks);
		
		System.out.println(ob.sub());
		ob.mul(100, 2);
        System.out.println(ob.div(10, 5));

	}
	
	

}
