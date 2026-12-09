package in.co.rays.inhenritance;

public class TestShape {
	public static void main(String[] args) {

		Circle c = new Circle();
		c.setBoderWidth(9);
		c.setColour("red");
		c.setRadius(76);
		
		System.out.println(c.getBoderWidth());
		System.out.println(c.getColour());
		System.out.println(c.getRadius());
		
		Rectangle r = new Rectangle();
		r.setBoderWidth(8);
		r.setColour("yelow");
		r.setLength(8);
		r.setWidth(9);
		

	}

}
