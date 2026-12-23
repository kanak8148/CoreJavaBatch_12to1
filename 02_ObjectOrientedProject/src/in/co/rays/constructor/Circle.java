package in.co.rays.constructor;

public class Circle extends Shape{
	
	private int radius;
	
	public Circle(int radius , int boderWidth , String colour) {
	super(boderWidth,colour);
	
		System.out.println(radius);
		
	}

}
