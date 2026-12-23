package in.co.rays.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestBufferReader {

	public static void main(String[] args) throws IOException {

		BufferedReader rb = new BufferedReader(
				new FileReader("C://Users//kanak//OneDrive//Desktop//inputoutput//hello.txt"));

		String line = rb.readLine();
		
		while(line != null) {
			System.out.println(line);
			line=rb.readLine();
		}
		rb.close();
	}

}
