package propertyFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadPropertiesFiles {

	public static void main(String[] args) throws IOException {
		Properties properties = new Properties();
		String filePath = System.getProperty("user.dir") + "\\data\\example.properites";
		FileInputStream fileInputStream = new FileInputStream(filePath);
		
		properties.load(fileInputStream);
		
		fileInputStream.close();
		
		// capture keys from the properties file
		Set<String> string = properties.stringPropertyNames();
		System.out.println(string);
		
		// read values from the properties file
		String name = properties.getProperty("Username");
		String email = properties.getProperty("email");
		String age = properties.getProperty("age");
		
		System.out.println(name + " " + email + " " + age);
		
		//read all keys and values
		for (String key : string) {
			System.out.println(key + "=" + properties.getProperty(key));
		}
		
		// capture keys from the properties file
		Set<Object> keySet = properties.keySet();
		System.out.println(keySet);
		
		// capture values from the properties file
		Collection<Object> values = properties.values();
		System.out.println(values);
		
	}

}
