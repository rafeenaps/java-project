package practicepg;

import java.util.Scanner;

public class AveragePg {

	public static void main(String[] args) {
		 
		

        Scanner sc = new Scanner(System.in);

        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter number: ");
            int num = sc.nextInt();

            sum = sum + num;
        }

        double average = sum / 10.0;

        System.out.println("Average = " + average);

	}

}
