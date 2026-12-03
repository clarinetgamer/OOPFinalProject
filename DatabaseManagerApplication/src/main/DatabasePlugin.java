package main;

public class DatabasePlugin {
	private String visiblename; 
	private String filename;
	private String tag;
	
	public DatabasePlugin(String visiblename, String filename, String tag) {
		this.visiblename = visiblename; 
		this.filename = filename;
		this.tag = tag;
	}
	public String getVisiblename() {
		return visiblename;
	}
	
	public void setVisiblename(String visiblename) {
		this.visiblename = visiblename;
	}
	
	public String getFilename() {
		return filename;
	}
	public String getTag() {
		return tag;
	}
	
	public void setTag(String tag) {
		this.tag = tag;
	}
	
}
