package main;

import java.io.*;


public class Main {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		FileIO.importStored();
		FileIO.checkDirectories();
		
		//tester code
		for (AudioPlugin p : PluginManager.plugins.values()) {
			System.out.println(p.toString());
		}
		
		//main loop
		while(true) {
			boolean exit = false;
			
			if(exit) { 
				FileIO.exportStored();
				break;
			}
		}

	}

}
