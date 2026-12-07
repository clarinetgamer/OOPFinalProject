package main;

import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

import javax.swing.DefaultListModel;

import com.google.gson.Gson;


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
							//checkOrAddPlugin(filename, files[i].getName(), folderType, PluginManager.plugins);
							checkOrAddPlugin(filename, folder + "/" + files[i].getName(), folderType, PluginManager.plugins);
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
			AudioPlugin existing = plugins.get(filename);
			if (folderType == 0) {
				existing.vst = true;
			} else if (folderType == 1) {
				existing.au = true;
			} else if (folderType == 2) {
				existing.aax = true;
			}
			
			if(database != null) {
				if(database.get(filename) != null & existing.getTag().equals("Untagged")) {
					existing.setVisibleName(database.get(filename).getVisibleName());
					existing.setTag(database.get(filename).getTag());
				}
			}
			
			//set fallback for when visible name is null
			String stored = existing.getVisibleName();
			if (stored == null || stored.isEmpty() || stored.equals(filename)) {
				String repaired = getVisibleName(filePath, folderType);
				if (repaired != null && !repaired.equals(stored)) {
					existing.setVisibleName(repaired);
				}
			}

		} else { // if it hasn't been added add it
			String visibleName = getVisibleName(filePath, folderType);
			AudioPlugin temp = new AudioPlugin(filename, visibleName != null ? visibleName : filename);
			if(database != null) {
				if(database.get(filename) != null) {
					temp.setVisibleName(database.get(filename).getVisibleName());
					temp.setTag(database.get(filename).getTag());
				}
			}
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
	
	
	
	
	public static String getVisibleName(String pluginPath, int fileType) {
		
		File plistFile = new File(pluginPath + "/Contents/Info.plist");
		if (!plistFile.exists()) {
			return null;
		}
		try {
			String name = readPlist(plistFile, "CFBundleName");
			// this one is also a possibility:
			if (name == null) {
				name = readPlist(plistFile, "CFBundleDisplayName");
				if(name == null) {
					name = readPlist(plistFile, "CFBundleExecutable"); 
				}
			}
			if (name == null) {
	            System.out.println("plist found, But doesnt have a name: " + pluginPath);
	        }
			return name;
		} catch (Exception e) {
			// Unreadable plist: fall back to the file name: in checkOrAddPlugin
			return null;
		}
	}

	// parses the plist and returns the value
	private static String readPlist(File plistFile, String key) throws IOException {
		ProcessBuilder builder = new ProcessBuilder(
	            "/usr/bin/plutil",
	            "-extract", key, // we pass it either CFBundleName or CFBundleDisplayName from getVisibleName
	            "raw",
	            "-o", "-",
	            plistFile.getAbsolutePath());
	    builder.redirectErrorStream(true); 
	    Process process = builder.start();

	    //the stream comes in bytes so we have to convert it to text
	    Scanner sc = new Scanner(process.getInputStream()).useDelimiter("\\A");
	    String value;
	    if (sc.hasNext()) { 
	    	value = sc.next().trim();
	    }
	    else {
	    	value = ""; 
	    }

	    boolean keyFound = false;
	    try {
	        keyFound = process.waitFor() == 0;
	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	        return null;
	    }
	    if (keyFound && !value.isEmpty()) {
	        return value;
	    } else {
	        return null;
	    }
	}
	
	public static void readFromDatabaseJSON() {
		Gson gson = new Gson();
		try (FileReader reader = new FileReader(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject/data.json")){ 
			DatabasePlugin[] in = gson.fromJson(reader, DatabasePlugin[].class);
			database = new HashMap<String, DatabasePlugin>();
			for (int i = 0; i < in.length; i ++) {
				database.put(in[i].getFilename(), in[i]);
			}
		} catch (Exception e1) {
			database = null;
		}
	}
}
