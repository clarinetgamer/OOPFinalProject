package main;

import java.io.Serializable;

public class DatabasePlugin implements Serializable {
	private String visibleName; 
	private String fileName;
	private String tag;
	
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
		return String.format("%-40s %-40s %-20s", visibleName, fileName, tag);
	}
	
	
}
