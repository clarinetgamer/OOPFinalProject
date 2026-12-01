package main;

import java.io.*;
import java.util.HashMap;


public class FileIO {
	public static HashMap<String, DatabasePlugin> database = new HashMap<String, DatabasePlugin>();	

	
	public static void importStored() {
		try {
			FileInputStream FIS = new FileInputStream("src/main/storage.bin");
			ObjectInputStream IS = new ObjectInputStream(FIS);
			PluginManager.plugins = (HashMap<String, AudioPlugin>) IS.readObject();
			IS.close();
		} catch (Exception e) {
			PluginManager.plugins = new HashMap<String, AudioPlugin>();
		}
	}
	
	public static void exportStored() throws IOException, FileNotFoundException {
		FileOutputStream FS = new FileOutputStream("src/main/storage.bin");
		ObjectOutputStream OS = new ObjectOutputStream(FS);
		OS.writeObject(PluginManager.plugins);
		OS.close();
	}

	// folder type 0 is vst or vst3 type 1 is au or component type type 2 is aax
	public static void extractPluginsFromFolder(String folder, int folderType) {
		File path = new File(folder);
		if (path.exists()) {
			File[] files = path.listFiles();
			if (files != null) {
				for (int i = 0; i < files.length; i++) {
					if (!files[i].getName().contains(".DS_Store")) { // gets rid of .ds store file
						if (files[i].getName().contains(".")) {
							String filename = formatFilename(files[i].getName());
							checkOrAddPlugin(filename, files[i].getName(), folderType, PluginManager.plugins);
						} else { //recursion for nested folder edge case
							extractPluginsFromFolder(folder + "/" + files[i].getName(), folderType);
						}
					}
				}
			}
		}
	}
	
	public static String formatFilename(String fullFilename) {
		int indexOfDot = fullFilename.indexOf('.');
		String filename = fullFilename.substring(0, indexOfDot);
		int indexOfHook;
		if(filename.contains("AAXHook")) { //fixes the issue especially with Izotope plugins where the names have hook on the end
			indexOfHook = filename.indexOf("AAXHook");
			filename = filename.substring(0, indexOfHook);
		} else if (filename.contains("AUHook")) {
			indexOfHook = filename.indexOf("AUHook");
			filename = filename.substring(0, indexOfHook);
		}
		return filename;
	}
	
	public static void checkOrAddPlugin(String filename, String filePath, int folderType, HashMap<String, AudioPlugin> plugins) {
		if (plugins.containsKey(filename)) { // if plugin has been added from another folder just check one of the bools
			if (folderType == 0) {
				plugins.get(filename).vst = true;
			} else if (folderType == 1) {
				plugins.get(filename).au = true;
			} else if (folderType == 2) {
				plugins.get(filename).aax = true;
			}
		} else { // if it hasn't been added add it
			AudioPlugin temp = new AudioPlugin(filename, getVisibleName(filePath,folderType));
			//need to add info from database here ***
			if (folderType == 0) {
				temp.vst = true;
			} else if (folderType == 1) {
				temp.au = true;
			} else if (folderType == 2) {
				temp.aax = true;
			}
			plugins.put(filename, temp);
		}
	}
	
	public static void checkDirectories() {
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/VST", 0);
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/VST3", 0);
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/Components", 1);
		extractPluginsFromFolder("/Library/Application Support/Avid/Audio/Plug-Ins", 2);
		extractPluginsFromFolder("/Library/Application Support/Avid/Audio/Plug-Ins (Unused)", 2);
	}
	
	public static String getVisibleName(String filePath, int fileType) {
		String temp = "";
		String infoFilePath = filePath + "/Contents/Info.plist";
		//parse info.plist for name here it's different for each of the three filetypes where the name is in the .info ***
		return temp;
	}
	
	public static void readFromDatabaseJSON() {
		//implement later
	}
}
