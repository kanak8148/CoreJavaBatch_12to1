package in.co.rays.serilization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestAccountSerializable {
	public static void main(String[] args) throws Exception, IOException {

		Account a = new Account("8877744485888", 45660.01 , 9909);

		ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("C://Users//kanak//OneDrive//Desktop//IOFOlders//Account.txt"));

		// Convert Account class object into byte stream: serialization
		out.writeObject(a);

		out.close();
		System.out.println("object serialized successfully");
// Agar Hamne objectInputsrem ka use kiya hai toh hame serilizable ya extranizable ko implement nahi kiya toh notserilizablexceptionn ayegiFss
		ObjectInputStream in = new ObjectInputStream(new FileInputStream("C://Users//kanak//OneDrive//Desktop//IOFOlders//Account.txt"));

		// Convert byte stream into Account class object: deserialization
		System.out.println(in.readObject());

		in.close();

	}
}
