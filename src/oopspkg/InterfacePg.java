package oopspkg;

	

interface BikeAcceleration{
	public void bikAcc();
}

interface Bike extends BikeAcceleration{
	
	public void wheels();
	//bikAcc();
	
}

class Yamaha implements Bike{

	@Override
	public void bikAcc() {
		System.out.println("Acceleration");
		
	}

	@Override
	public void wheels() {
		System.out.println("bike wheels");
		
	}
	
}
public class InterfacePg {

	public static void main(String[] args) {
		Yamaha ob=new Yamaha();
		ob.bikAcc();
		ob.wheels();
		

	}

}
