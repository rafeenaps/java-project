package newpackage;

public class Operators {

	public static void main(String[] args) {
		// operators
		
		//Arithmetic operators -,+,/,*,%
		System.out.println(5+9+"L"+25+30);
		int a=40,b=20;
		System.out.println("Value of a+b= "+(a+b));
		System.out.println("Value of a-b="+(a-b));
		System.out.println("Value of a*b="+(a*b));
		System.out.println("Value of a/b="+(a/b));
		System.out.println("Value of a%b="+(a%b));
		
		//Relational operators ==,<,>,>=,<=,!=
		
		System.out.println("Value of a==b:"+(a==b));
		System.out.println("Value of a>b:"+(a>b));
		System.out.println("Value of a<b:"+(a<b));
		System.out.println("Value of a>=b:"+(a>=b));
		System.out.println("Value of a<=b:"+(a<=b));
		System.out.println("Value of a!=b:"+(a!=b));
		
		//assignment operators
		
		
		System.out.println("Value of a+=b:"+(a+=b)); // a=a+b  a=60
		System.out.println("Value of a-=b:"+(a-=b)); // a=a-b= a=60  b=20
		System.out.println("Value of a*=b:"+(a*=b)); 
		System.out.println("Value of a/=b:"+(a/=b));
		
		//Logical operators : &&,||,!
		
	//  A   B   A&&B   A||B  !A  !B
	//  1   1    1      1     0   0
	//  1   0    0      1     0   1
	//  0   1    0      1     1   0
	//  0   0    0      0     1   1
		
		String userName="Abc";
		String passWord="Abc123";	
		System.out.println((userName=="Abcd"&& passWord=="Abc123"));
		System.out.println(userName=="Abcd"|| passWord=="Abc123");
		System.out.println(!(userName=="Abcd")); //!A
		
		//Unary operators : ++,--
		
		int x=5;
		System.out.println(x++); //post increment
		System.out.println(x);
		System.out.println(x--); //post decrement
		System.out.println(x);
 
		System.out.println(++x);//6
		System.out.println(--x);//5
		
		
		//Ternary operators
		//Variable name = condition?"exp1":"exp2"
		
		int c1=10, c2=20;
		String s=c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(s);
		
		
		
		
		// 
	}

}
