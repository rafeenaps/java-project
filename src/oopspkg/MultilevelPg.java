package oopspkg;


	
	class TvRemote{
		public void power()
		{
			System.out.println("Power Method");
		}
		public void volume()
		{
			System.out.println("Volume Method");
		}
	}
	class SmarttvRemote extends TvRemote{
		public void voice()
		{
			System.out.println("Voice Method");
		}
	}
	
	class Tv extends SmarttvRemote{
		public void channel()
		{
			System.out.println("Channel Method");
		}
	}
	public class MultilevelPg {
	public static void main(String[] args) {
		Tv ob=new Tv();
		ob.power();
		ob.volume();
		ob.voice();
		ob.channel();
		

	}

}
