package controlstructure;

import java.util.Scanner;

public class ReversePg {

	public static void main(String[] args) {
		Scanner  sc=new Scanner(System.in);
		System.out.println("Enter a number");
		
		int num=sc.nextInt();//678   8   678%10=8   678/10=67%10=7
		
		int rev=0;
		int rem=0;
		
		while(num>0)//678              67             6
		{
			rem=num%10;//678%10=8     67%10=7        6%10=6
			rev=rev*10+rem;//0+8=8      80+7=87       870+6=876
			num=num/10;//678/10=67      67/10=6       6/10=0
			
		}
		System.out.println("Reversed number is:"+rev);
		sc.close();
	}

}
