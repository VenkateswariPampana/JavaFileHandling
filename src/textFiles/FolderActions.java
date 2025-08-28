package textFiles;

import java.io.File;

public class FolderActions {

	// Create Folder
	public static void createFolder(String filePath) {
		File folder = new File(filePath);
		if (!folder.exists()) {
			folder.mkdir();
			System.out.println("Folder is created in "+ filePath);
		}
	}
	
	// Check Folder exists or not
	public static boolean checkFolderExists(String filePath) {
		File folder = new File(filePath);
		return folder.exists();
	}
	
	// renaming the existing folder
	public static void renameFolder(String oldFilePath, String newFilePath) {
		File oldFolder = new File(oldFilePath);
		File newFolder = new File(newFilePath);
		
		if (oldFolder.exists()) {
			oldFolder.renameTo(newFolder);
			System.out.println("Folder is renamed into " + newFilePath);
		}
	}
	
	// deleting the folder. Note: before deleting the folder, delete all files inside that folder
	public static void deleteFolder(String filePath) {
		File folder = new File(filePath);
		if (folder.exists()) {
			for(File file : folder.listFiles()) {
				file.delete();
			}
			folder.delete();
			System.out.println("Folder is deleted from " + filePath);
		}
	}
	
	public static void main(String[] args) {
		
		String filepath = "C:\\Users\\pampa\\Downloads\\test";
		String newFilePath = "C:\\Users\\pampa\\Downloads\\demo";
		
		createFolder(filepath);

		boolean folderExists = checkFolderExists(filepath);
		System.out.println("Folder exists " + folderExists);
		
		renameFolder(filepath, newFilePath);
		
		deleteFolder(newFilePath);
	}

}
