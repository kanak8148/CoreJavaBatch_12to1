package in.co.rays.io;

import java.io.FileReader;
import java.io.IOException;

public class TestFileReader {

	public static void main(String[] args) throws Exception {
		
		FileReader file = new FileReader("C://Users//kanak//OneDrive//Desktop//inputoutput//hello.txt");
		
		int i =file.read();
		while(i != -1) {
			
			System.out.println((char) i + " = " + i);
			i = file.read();
			
		}
		file.close();
		
		
		
		
		
	
		
		

		
	}

}
