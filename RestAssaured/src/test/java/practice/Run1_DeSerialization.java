package practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

import org.testng.annotations.Test;


public class Run1_DeSerialization {
@Test
public void ser() throws Throwable {
	//public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream input= new FileInputStream("./f.txt");
		ObjectInputStream objin= new ObjectInputStream(input);
		NFSGame user1obj=(NFSGame)objin.readObject();
		System.out.println(user1obj.name);
		System.out.println(user1obj.level);
		System.out.println(user1obj.score);
		System.out.println(user1obj.life);
	}

}
