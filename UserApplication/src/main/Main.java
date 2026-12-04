package main;

import java.io.*;
import javax.swing.*;


public class Main {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		FileIO.refreshPluginList();
		
		//tester code
		for (AudioPlugin p : PluginManager.plugins.values()) {
			System.out.println(p.toString());
		}
		
		SwingUtilities.invokeLater(() -> new browsePluginsGUI());
		
		/*
		//main loop
		while(true) {
			boolean exit = false;
			
			
			if(exit) { 
				System.out.println("done");
				FileIO.exportStored();
				break;
			}
		}*/
		
		

	}

}
