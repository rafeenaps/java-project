package practicepg;

import java.util.Scanner;

public class SumEvenodd {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        int evenSum = 0;
	        int oddSum = 0;

	        System.out.println("Enter 5 numbers:");

	        for (int i = 1; i <= 5; i++) {
	            int num = sc.nextInt();

	            if (num % 2 == 0) {
	                evenSum = evenSum + num;
	            } else {
	                oddSum = oddSum + num;
	            }
	        }

	        System.out.println("Even sum = " + evenSum);
	        System.out.println("Odd sum = " + oddSum);

	}

}
