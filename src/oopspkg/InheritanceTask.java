package oopspkg;
class Member{
	String name="rafeena";
	int age;
	long phoneno;
	String address;
	int salary;
	public void printDetails()
	{
		System.out.println("name:"+name);
		System.out.println("age:"+age);
		System.out.println("phnoeno:"+phoneno);
		System.out.println("address:"+address);
		System.out.println("salary:"+salary);
	}
}
class Employee1 extends Member{
	String member_specialization;
	
}
class Manager extends Member{
	String department;
	
}

public class InheritanceTask {

	public static void main(String[] args) {
		Employee1 ob=new Employee1();
		ob.name="rafeena";
		ob.age=25;
		ob.phoneno=9526883069L;
		ob.address="ernakulam";
		ob.salary=25000;
		ob.printDetails();
		
		System.out.println(ob.member_specialization="testing");
		
		Manager ob1=new Manager();
		
		ob1.name="anu";
		ob1.age=26;
		ob1.phoneno=9526883069L;
		ob1.address="kollam";
		ob1.salary=25000;
		ob1.printDetails();
		
		System.out.println(ob1.department="IT");
	
	

	}

}
