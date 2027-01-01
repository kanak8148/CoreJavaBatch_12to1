package in.co.rays.constructor;

public class Circle extends Shape{
	
	private int radius;
	
	public Circle() {
		System.out.println("its defalut constructor");
	}
	
	public Circle( int boderWidth ,String colour , int radius) {
		super(boderWidth,colour);
		this.radius=radius;
		System.out.println(radius);
		
	}

}
