package main;

import java.io.*;
import javax.swing.*;


public class Main {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		
		// when close, export 
		Runtime.getRuntime().addShutdownHook(new Thread(() ->
	    	{
				try {
					FileHandler.exportStored();
				} catch (FileNotFoundException e) {
					e.printStackTrace();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		));

		
		SwingUtilities.invokeLater(() -> new MainGUI());
		

		

	}

}
