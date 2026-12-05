package main;


public class DatabasePlugin {
	public String visibleName; 
	public String fileName;
	public String tag;
	
	public DatabasePlugin() {}//required for json writing
	
	public DatabasePlugin(String visibleName, String fileName, String tag) {
		this.visibleName = visibleName; 
		this.fileName = fileName;
		this.tag = tag;
	}
	public String getVisibleName() {
		return visibleName;
	}
	
	public String getFilename() {
		return fileName;
	}
	
	public String getTag() {
		return tag;
	}

}
