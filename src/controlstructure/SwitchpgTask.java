package controlstructure;

public class SwitchpgTask {

	public static void main(String[] args) {
		//basic calculator
		int a=5,b=10;
		
		char c='+';
		
		switch(c)
		{

		case '+':System.out.println("Result="+(a+b));
		break;
		case '-':System.out.println("Result="+(a-b));
		break;
		case '*':System.out.println("Result="+(a*b));
		break;
		case '/':System.out.println("Result="+(a/b));
		break;
		case '%':System.out.println("Result="+(a%b));
		break;
		default:System.out.println("Invalid operator");
		}

	}

}
