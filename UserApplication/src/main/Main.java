package main;

import java.io.*;
import javax.swing.*;


public class Main {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		
		FileIO.importStored();
//		for(AudioPlugin p: PluginManager.plugins.values()) {
//			System.out.println(p.getVisibleName());
//		}
		FileIO.readFromDatabaseJSON();
		FileIO.checkDirectories();
		
		// when close, export 
		Runtime.getRuntime().addShutdownHook(new Thread(() ->
	    	{
				try {
					FileIO.exportStored();
				} catch (FileNotFoundException e) {
					e.printStackTrace();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		));

		
		SwingUtilities.invokeLater(() -> new mainGUI());
		

		

	}

}
