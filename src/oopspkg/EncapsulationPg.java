package oopspkg;

public class EncapsulationPg {
	private int stId;
	private String stName;
	private int stAge;
	

	public int getStId() {
		return stId;
	}


	public void setStId(int stId) {
		this.stId = stId;
	}


	public String getStName() {
		return stName;
	}


	public void setStName(String stName) {
		this.stName = stName;
	}


	public int getStAge() {
		return stAge;
	}


	public void setStAge(int stAge) {
		this.stAge = stAge;
	}


	public static void main(String[] args) {

		EncapsulationPg ob=new EncapsulationPg();
		ob.setStId(101);
		ob.getStId();
		System.out.println(ob.getStId());

	}

}
