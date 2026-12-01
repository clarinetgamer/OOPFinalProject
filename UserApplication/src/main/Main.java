package main;

import java.io.File;
import java.util.HashMap;

public class Main {

	// folder type 0 is vst or vst3 type 1 is au or component type type 2 is aax
	public static void extractPluginsFromFolder(String folder, int folderType) {
		File path = new File(folder);
	}
	
	public static void checkDirectories() {
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/VST", 0);
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/VST3", 0);
		extractPluginsFromFolder("/Library/Audio/Plug-Ins/Components", 1);
		extractPluginsFromFolder("/Library/Application Support/Avid/Audio/Plug-Ins", 2);
		extractPluginsFromFolder("/Library/Application Support/Avid/Audio/Plug-Ins (Unused)", 2);
	}

	public static void main(String[] args) {
		checkDirectories();
		
	}

}
