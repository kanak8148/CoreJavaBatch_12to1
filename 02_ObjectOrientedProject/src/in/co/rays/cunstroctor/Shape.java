package in.co.rays.cunstroctor;

public class Shape {

	private int boderWidth;
	private String colour;

//Deaflut constructor
	public Shape() {
		System.out.println("Its Defalut Constructor");
	}

//Prameterrized Constructor
	public Shape(String colour) {
		this();
		this.colour = colour;
		System.out.println(colour);
	}

	public Shape(String colour, int boderWidth) {
		this(colour);
		this.boderWidth = boderWidth;
		System.out.println(boderWidth);
	}

}
