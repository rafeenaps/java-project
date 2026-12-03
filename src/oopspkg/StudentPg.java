package oopspkg;

public class StudentPg {
	
	int stId;
	
	String stName;
	
	int marks;
	
	public StudentPg(int stId,String stName,int marks)
	{
	this.stId=stId; 
	this.stName=stName;
	this.marks=marks;
	
	}
	
	public void printDetails()
	
	{

	System.out.println("Student id:"+stId);
	System.out.println("Student Name:"+stName);
	System.out.println("Student marks:"+marks);

	}
	
	public static void main (String[] args) {

	StudentPg st1=new StudentPg(104, "ABC",25);
	st1.printDetails();
	StudentPg st2=new StudentPg (105, "FGH" ,23); 
	st2.printDetails();
	


		

	}

}

