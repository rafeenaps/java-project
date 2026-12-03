package newpackage;

import java.util.Scanner;

public class VowelCount {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.next();// h   e    l  l   o
		char[] c=s.toCharArray();
		int vowelcount=0;
		for (char temp:c) //e
		{
			if(temp=='a'  ||  temp=='e'  ||  temp=='i'  ||  temp=='o'  || temp=='u')
			{
				vowelcount++;
			}
		}
		System.out.println("Total no of vowels in entered string :"+vowelcount);
sc.close();
	}

}
