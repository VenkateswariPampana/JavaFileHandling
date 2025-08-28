package textFiles;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileActions {

	//  Creating a file
	public static void createFile(String filePath) {
		File file = new File(filePath);
		try {
			if (file.createNewFile()) {
				System.out.println("File is created....");
			} else {
				System.out.println("File is not created");
			}
		} catch (IOException e) {		
			e.printStackTrace();
		}
		
	}
	
	// writing text in the file
	public static void writeFile(String filePath) {
		try {
			FileWriter fileWriter = new FileWriter(filePath);

			fileWriter.write("Selenium with java\n");
			fileWriter.append("Selenium with phython\n");
			fileWriter.append("Selenium with C#\n");
			fileWriter.append("Selenium with Ruby\n");
			System.out.println("Successfully wrote the text.....");
			fileWriter.close();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
	
	// read text from the file
	public static void readFile(String filePath) {
		try {
			File fileReader = new File(filePath);
			Scanner sc = new Scanner(fileReader);
			
			while (sc.hasNextLine()) {
				String data = sc.nextLine();
				System.out.println(data);
			}
			sc.close();
		} catch (FileNotFoundException e) {
			System.out.println("File not found" + e.getMessage());
		}
	}
	
	// rename file
	public static void renameFile(String oldFilePath, String newFilePath) {
		File oldFile = new File(oldFilePath);
		File newFile = new File(newFilePath);
		
		if (oldFile.renameTo(newFile)) {
			System.out.println(oldFile.getName() + " renamed into " + newFile.getName());
		} else {
			System.out.println("This file cannot be renamed");
		}
	}
	
	// delete file
	public static void deleteFile(String filePath) {
		File file = new File(filePath);
		
		if (file.delete()) {
			System.out.println(file.getName() + " file is deleted");
		} else {
			System.out.println("Unable to delete the file");
		}
	}
	
	public static void main(String[] args) {
		
		String filePath = "C:\\Users\\pampa\\Downloads\\test.txt";
		String newFilePath = "C:\\Users\\pampa\\Downloads\\demo.txt";
				
		createFile(filePath);
		
		writeFile(filePath);
		
		readFile(filePath);
		
		renameFile(filePath, newFilePath);
		
		deleteFile(newFilePath);

	}

}
