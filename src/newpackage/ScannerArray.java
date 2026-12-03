package newpackage;

import java.util.Scanner;

public class ScannerArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter size of array :");
		
		int arraySize =sc.nextInt();
		
		int marks[]=new int[arraySize];
		System.out.println("Enter array elements;");
		
		for(int i=0;i<arraySize;i++)
		{
        
		marks[i]=sc.nextInt();
	    }
		System.out.println("Entered numbers");
		for(int i=0;i<arraySize;i++)
		{
			System.out.println(marks[i]);
		}
       sc.close();
}
}
