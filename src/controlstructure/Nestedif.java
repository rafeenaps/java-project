package controlstructure;

public class Nestedif {

	public static void main(String[] args) {
		
		int age=15,weight=45;
		
		if(age>=18)
		{
			if(weight>50)
			{
				System.out.println("Eligible for blood donation");
			}
			else
			{
				System.out.println("Not eligible:under weight");
			}
			
		}
		else
		{
			System.out.println("Not eligible : minor");
		}

	}

}
