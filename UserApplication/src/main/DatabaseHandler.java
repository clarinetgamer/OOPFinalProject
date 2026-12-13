package main;

import java.io.FileReader;
import java.util.HashMap;

import com.google.gson.Gson;

public class DatabaseHandler {
	public DatabaseHandler() {}
	
	private HashMap<String, DatabasePlugin> database = new HashMap<String, DatabasePlugin>();	
	
	public HashMap<String, DatabasePlugin> getDatabase() {
        return database;
    }
	
	public void readFromDatabaseJSON() {
		Gson gson = new Gson();
		try (FileReader reader = new FileReader(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject/data.json")){ 
			DatabasePlugin[] in = gson.fromJson(reader, DatabasePlugin[].class);
			
			database.clear();
			
			//database = new HashMap<String, DatabasePlugin>();
			for (int i = 0; i < in.length; i ++) {
				database.put(in[i].getFilename(), in[i]);
			}
		} catch (Exception e1) {
			database = null;
		}
	}
	
	
	
	// database handler passes an array list to the file handler, which uses readfrom database

}
