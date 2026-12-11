package in.co.rays.cunstroctor;

public class Circle extends Shape {

	private int radius;

	public Circle() {
		System.out.println("Default constructor of circle");
	}

	public Circle(String colour, int boderWidth, int radius) {
		super(colour, boderWidth);
		this.radius = radius;

		System.out.println(radius);
	}

}
