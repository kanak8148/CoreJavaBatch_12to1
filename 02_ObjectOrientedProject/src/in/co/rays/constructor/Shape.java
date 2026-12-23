package in.co.rays.constructor;

public class Shape {
	protected int boderWidth;
	protected String colour;

	// Default constructor
	public Shape() {
		System.out.println("its default constructor");

	}

	public Shape(int boderWidth) {
		this();
		this.boderWidth = boderWidth;
		System.out.println(boderWidth);
	}

	public Shape(int boderWidth, String colour) {
		this(boderWidth);
		this.colour = colour;
		System.out.println(colour);
	}
	
	
	

}
