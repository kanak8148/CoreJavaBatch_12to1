package in.co.raysabstariction;

public abstract class Shape {

	private int boderWidth;
	private String colour;

	public int getBoderWidth() {
		return boderWidth;
	}

	public void setBoderWidth(int boderWidth) {
		this.boderWidth = boderWidth;
	}

	public String getColour() {
		return colour;
	}

	public void setColour(String colour) {
		this.colour = colour;
	}

	public abstract void area();

}
