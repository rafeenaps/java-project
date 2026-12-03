package controlstructure;

import java.util.Scanner;

public class ArmstrongPg {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		 int n= sc.nextInt();//153  153%10=3
		 int temp=n;
		 int sum=0;
		 int rem;
		 
		 while(n>0)//153>0
		 {
			 rem=n%10;//153%10=3
			 sum=sum+rem*rem*rem; //0+27  27+5*5*5=152  152+1*1*1=153
			 n=n/10;//153/10=15  15/10
			 
		 }
		 if(temp==sum)
		 {
			 System.out.println("Entered number is an armstrong number");
		 }
		 else
		 {
			 System.out.println("Not an armstrong number");
		 }
		 
sc.close();
	}

}
