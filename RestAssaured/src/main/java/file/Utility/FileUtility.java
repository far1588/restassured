package file.Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

	public String getDataFromPropertiesFile(String Key) throws IOException {
		FileInputStream fis=new FileInputStream("./configEnvdata/configEnvCdata.properties");
		Properties p =new Properties();
		p.load(fis);
		String data=p.getProperty(Key);
		return data;
	}

	
	
}
