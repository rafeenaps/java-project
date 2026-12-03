package oopspkg;


	class BasicAnimal {
	    public void eat()
	    {
	        System.out.println("Eat Method");
	    }

	    public void sleep() {
	        System.out.println("Sleep Method");
	    }
	}

	class Monkey extends BasicAnimal{
	    public void jump() 
	    {
	        System.out.println("Jump Method");
	    }

	    public void bite()
	    {
	        System.out.println("Bite Method");
	    }
	}

	class Human extends Monkey {
	    public void speak()
	    {
	        System.out.println("Speak Method");
	    }
	}
		
	
	public class InheritancePgg {
	public static void main(String[] args) {
		Human ob = new Human();

		ob.speak();
		ob.jump();
		ob.bite();
		ob.eat();
		ob.sleep();

	}

}
