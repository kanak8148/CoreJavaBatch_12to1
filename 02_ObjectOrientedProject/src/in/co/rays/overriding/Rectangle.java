package in.co.rays.overriding;

public class Rectangle extends Shape {
	private int height;
	private int width;

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}
	
	@Override
	public void area() {
		// TODO Auto-generated method stub
		System.out.println("Area of Recytangle" + height*width);
	}

}
