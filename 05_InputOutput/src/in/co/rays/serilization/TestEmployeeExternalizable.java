package in.co.rays.serilization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestEmployeeExternalizable {
	public static void main(String[] args) throws Exception {

		Employee e = new Employee(1, "Ram");

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("C://Users//kanak//OneDrive//Desktop//IOFOlders//employ.txt"));

		out.writeObject(e);

		out.close();

		System.out.println("object serialized successfully");

		ObjectInputStream in = new ObjectInputStream(new FileInputStream("C://Users//kanak//OneDrive//Desktop//IOFOlders//employ.txt"));

		System.out.println(in.readObject());

		in.close();

	}

}
