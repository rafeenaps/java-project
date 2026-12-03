package oopspkg;

public class MethodoverLoading {
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	
public void add(int a,int b)
{
	int sum=a+b;
	System.out.println(sum);
}

public void add(double a,double b)
{
	double c=a+b;
	System.out.println(c);
}
public void add(int a,int b, int c)
{
	int sum=a+b+c;
	System.out.println(sum);
}

	public static void main(String[] args) {
		MethodoverLoading ob=new MethodoverLoading();
		ob.add();
		ob.add(10,30);
		ob.add(25.5,32.6);
		ob.add(10,20,30);
		

	}

}
