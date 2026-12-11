package in.co.rays.overriding;

public class TestShape {
	public static void main(String[] args) {

		Shape s = new Circle();//Refrence 

		Circle c = (Circle) s;// typcasting
		
		c.setRaidus(9);
		c.area();

	}
}