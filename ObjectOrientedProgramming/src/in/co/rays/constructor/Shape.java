package in.co.rays.constructor;

public class Shape {
	
	protected String colour ;
	protected int boderWidth;
	//Default Constructor
	public Shape() {
		System.out.println("its deafult constructor of shape class");
	}
	
	//parmeterrised constructor
	public Shape(String colour) {
		this();
		this.colour=colour;
		System.out.println(colour);
		
	}
	
	public Shape(int boderWidth , String colour) {
		
		this(colour);
		this.boderWidth=boderWidth;
		System.out.println(boderWidth);
		
	}
	
	

}
