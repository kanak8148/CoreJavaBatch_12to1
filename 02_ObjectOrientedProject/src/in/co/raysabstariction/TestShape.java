package in.co.raysabstariction;

public class TestShape {

	public static void main(String[] args) {

		Shape s = new Circle();
		Circle c =  (Circle)s;
		c.setRadius(6);
		
		s.area();
	

	}

}
