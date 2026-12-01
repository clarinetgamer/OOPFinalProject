package main;

import java.io.File;
import java.util.HashMap;

public class Main {
	// note: it may be better to put the extractPlugins function in it's own class

	public static HashMap<String, AudioPlugin> plugins = new HashMap<String, AudioPlugin>();
	public static HashMap<String, DatabasePlugin> database = new HashMap<String, DatabasePlugin>();

	
	// folder type 0 is vst or vst3 type 1 is au or component type type 2 is aax
	public static void extractPluginsFromFolder(String folder, int folderType) {
		File path = new File(folder);
		if (path.exists()) {
			File[] files = path.listFiles();
			if (files != null) {
				for (int i = 0; i < files.length; i++) {
					if (!files[i].getName().contains(".DS_Store")) { // gets rid of .ds store file
						if (files[i].getName().contains(".")) {
							int indexOfDot = files[i].getName().indexOf('.');
							String filename = files[i].getName().substring(0, indexOfDot);
							int indexOfHook;
							if(filename.contains("AAXHook")) {
								indexOfHook = filename.indexOf("AAXHook");
								filename = files[i].getName().substring(0, indexOfHook);
							} else if (filename.contains("AUHook")) {
								indexOfHook = filename.indexOf("AUHook");
								filename = files[i].getName().substring(0, indexOfHook);

								
							}
							
							//I also need to add getting the visible name from the .info file still and it's in a different spot in the file for each type

							if (plugins.containsKey(filename)) { // if plugin has been added from another folder just check one of the bools
								if (folderType == 0) {
									plugins.get(filename).vst = true;
								} else if (folderType == 1) {
									plugins.get(filename).au = true;
								} else if (folderType == 2) {
									plugins.get(filename).aax = true;
								}
							} else { // if it hasn't been added add it
								AudioPlugin temp = new AudioPlugin(filename);
								
								//need to add info from database
								
								if (folderType == 0) {
									temp.vst = true;
								} else if (folderType == 1) {
									temp.au = true;
								} else if (folderType == 2) {
									temp.aax = true;
								}
								plugins.put(filename, temp);
							}

						} else { 
							// if there is an additional nested system of folders this will grab everything
							// for example plugin alliance has a folder inside vst for me filled with more vsts
							extractPluginsFromFolder(folder + "/" + files[i].getName(), folderType);
						}
					}
				}
			}
		}
	}

	public static void checkDirectories() {
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/VST", 0);
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/VST3", 0);
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/Components", 1);
		extractPluginsFromFolder("/Library/Application Support/Avid/Audio/Plug-Ins", 2);
		extractPluginsFromFolder("/Library/Application Support/Avid/Audio/Plug-Ins (Unused)", 2);
	}
	
	public static void readFromDatabaseJSON() {
		//implement later
	}

	public static void main(String[] args) {
		checkDirectories();

		for (AudioPlugin p : plugins.values()) {
			System.out.println(p.toString());
		}

	}

}
