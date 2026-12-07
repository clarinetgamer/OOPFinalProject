package main;


public class DatabasePlugin {
	private String visibleName; 
	private String fileName;
	private String tag;
	
	public DatabasePlugin() {}//required for json writing
	
	public DatabasePlugin(String visibleName, String fileName, String tag) {
		this.visibleName = visibleName; 
		this.fileName = fileName;
		this.tag = tag;
	}
	public String getVisibleName() {
		return visibleName;
	}
	
	public void setVisibleName(String visibleName) {
		this.visibleName = visibleName;
	}
	
	public String getFilename() {
		return fileName;
	}
	
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getTag() {
		return tag;
	}
	
	public void setTag(String tag) {
		this.tag = tag;
	}
	@Override
	public String toString() {
		return String.format("%-37s %-41s %-16s", visibleName, "|  "+fileName, "|  "+tag);
	}
	
	
}
