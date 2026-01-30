package practice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Run1_Serialization {

	public static void main(String[] args) throws IOException {
		//object of NFSGame
		 NFSGame userobj= new  NFSGame("bro", 10, 2000, 3);
		 //java representation of physical file
		 FileOutputStream fileout=new FileOutputStream("./f.txt");
		 //serialization- objectOutPutStream is a class
		 //convert java object into binary
		 ObjectOutputStream objout = new ObjectOutputStream(fileout);
		 //writeObject is a method of objectoutputstream
		 //write java object into binary file
		 objout.writeObject(userobj);
		 System.out.println("===END===");
		 
	}
}
