package in.co.rays.io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TestBufferWriter {
	public static void main(String[] args) throws IOException {
		
	
	BufferedWriter file = new BufferedWriter(new FileWriter("C://Users//kanak//OneDrive//Desktop//Test2.txt"));

	file.write("public class Hello {");
	file.newLine();
	file.write("  public static void main(String[] args) {");
	file.newLine();
	file.write("   System.out.println(\"hello world\");");
	file.newLine();
	file.write(" }" + "\n" + "}");

	System.out.println("java file write successfully");

	file.close();

}}



