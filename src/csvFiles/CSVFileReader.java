package csvFiles;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class CSVFileReader {

	public static void main(String[] args) throws IOException {
		// approach 1
		String filePath = System.getProperty("user.dir") + "\\data\\test.csv";
		/*File file = new File(filePath);
		
		Scanner sc = new Scanner(file);
		sc.useDelimiter(",");
		while (sc.hasNext()) {
			System.out.println(sc.next());
		}
		sc.close();*/
		
		//approach 2 using FileReader and BufferedReader classes		
		FileReader fileReader = new FileReader(filePath);
		BufferedReader bufferedReader = new BufferedReader(fileReader);
		
		String reader;
		while((reader = bufferedReader.readLine()) != null) {
			String[] data = reader.split(",");
			
			for (String line : data) {
				System.out.println(line + "\t");
			}
			System.out.println();
		}
		bufferedReader.close();
	}
}
