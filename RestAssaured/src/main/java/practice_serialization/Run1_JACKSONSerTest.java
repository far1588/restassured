package practice_serialization;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Run1_JACKSONSerTest {

	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		Project pobj= new Project("Orange","D",10,"created");
		ObjectMapper objM= new ObjectMapper();
		objM.writeValue(new File("./proj1.json"), pobj);
	}
}
