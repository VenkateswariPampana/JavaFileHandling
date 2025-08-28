package propertyFile;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WritePropertiesFiles {

	public static void main(String[] args) throws IOException {
		
		Properties properties = new Properties();
		properties.setProperty("Username", "venky");
		properties.setProperty("email", "abc@gmail.com");
		properties.setProperty("age", "26");
		
		String path = System.getProperty("user.dir") + "\\data\\example.properites";
		
		FileOutputStream fileOutputStream = new FileOutputStream(path);
		properties.store(fileOutputStream, "Sample data in properties file.....");
		fileOutputStream.close();
		
		System.out.println("Properties has been written into " + path);	
	}
}
