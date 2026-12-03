package oopspkg;

abstract class Car{
	abstract public void speed();
	abstract public void mileage();
	public void wheels() {
		System.out.println("car wheels");
	}
}
 class Kia extends Car{

	@Override
	public void speed() {
		System.out.println("Kia speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("Kia mileage");
		
	}
	 
 }
 class Honda extends Car{

	@Override
	public void speed() {
		System.out.println("Honda speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("Honda mileage");
		
	}
	 
 }
public class AbstractionPg {

	public static void main(String[] args) {
		Kia ob=new Kia();
		ob.speed();
		ob.mileage();
		ob.wheels();
		

	}

}
