package oopspkg;

public class Employee {

	int empId;
	String empName;
	String empDesgn;
	
	public void printDetails()
	{
		System.out.println("Employee name:"+empName);
		System.out.println("Employee id:"+empId);
		System.out.println("Employee designation:"+empDesgn);
	}
	
	
	
	
	public static void main(String[] args) {
		
		Employee emp1=new Employee();
		emp1.empId=101;
		emp1.empName="Ved";
		emp1.empDesgn="Doctor";
		emp1.printDetails();
		
		Employee emp2=new Employee();
		emp2.empId=102;
		emp2.empName="RigVed";
		emp2.empDesgn="Doctor";
		emp2.printDetails();
		
		
		

	}

}
