package practicepg;

import java.util.Scanner;

public class ReversePgg {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter a number");
		int num=sc.nextInt();//12345   5  12345%10=5
		
		int rev=0;
		int rem=0;
		while(num>0)
		{
			rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		System.out.println(+rev);

	}

}
