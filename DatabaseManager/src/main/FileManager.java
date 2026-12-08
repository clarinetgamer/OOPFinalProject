package main;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

import javax.swing.DefaultListModel;

import com.google.gson.Gson;

public class FileManager {
	
	//Needed for json conversion
	private Gson gson = new Gson();
	
	public FileManager() {
		
	}
	
	// IO Functions
	public DefaultListModel<DatabasePlugin> loadPlugins() {
		DefaultListModel<DatabasePlugin> plugins; 
		try (FileReader reader = new FileReader(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject/data.json")){ 
			DatabasePlugin[] in = gson.fromJson(reader, DatabasePlugin[].class);
			plugins = new DefaultListModel<DatabasePlugin>();
			for (int i = 0; i < in.length; i ++) {
				plugins.addElement(in[i]);
			}
		} catch (Exception e1) {
			//e1.printStackTrace();
			File directory = new File(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject");
			boolean directoryCreated = directory.mkdir();
			plugins = new DefaultListModel<DatabasePlugin>();
		}
		return plugins;
	}
	
	public void exportPlugins(DefaultListModel<DatabasePlugin> plugins) {
		DatabasePlugin[] save = new DatabasePlugin[plugins.getSize()];
		for(int i = 0; i < plugins.getSize(); i ++) {
			save[i]=plugins.getElementAt(i);
		}
		try (FileWriter writer = new FileWriter(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject/data.json")){
			gson.toJson(save, writer);
		} catch (Exception e1) {
			//e1.printStackTrace();
		}
	}
}
