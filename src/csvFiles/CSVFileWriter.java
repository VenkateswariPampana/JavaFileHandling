package csvFiles;

import java.io.FileWriter;
import java.io.IOException;

public class CSVFileWriter {

	public static void main(String[] args) throws IOException {
		
		String filePath = System.getProperty("user.dir") + "\\data\\test.csv";
		FileWriter fileWriter = new FileWriter(filePath);
		
		fileWriter.append("name,email,age\n");
		fileWriter.append("john,john@gmail.com,20\n");
		fileWriter.append("scott,scott@gmail.com,30\n");
		fileWriter.append("tim,tim@gmail.com,40\n");
		fileWriter.close();
		
		System.out.println("CSV file created at " + filePath);
	}
}
