package in.co.rays.overriding;

public class Circle extends Shape {

	private int raidus;

	public int getRaidus() {
		return raidus;
	}

	public void setRaidus(int raidus) {
		this.raidus = raidus;
	}
	
	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("Area of circle" + Math.PI*raidus*raidus);
	}

}
