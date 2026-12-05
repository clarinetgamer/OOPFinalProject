package main;

import java.io.Serializable;

public class AudioPlugin implements Serializable {
	private String visibleName;
	private String fileName;
	public boolean vst; 
	public boolean au; 
	public boolean aax; 
	private String tag; // Come up with tag list options to pull from ***
	private String comments; 
	
	public AudioPlugin(String filename, String visname) {
		this.fileName = filename;
		this.visibleName = visname;
		this.vst = false;
		this.au = false;
		this.aax = false;
		this.tag = "untagged";
		this.comments = "";
	}
	public String getVisibleName() {
		return visibleName;
	}
	public void setVisibleName(String visibleName) {
		this.visibleName = visibleName;
	}
	public String getFileName() {
		return fileName;
	}
	public String getTag() {
		return tag;
	}
	public void setTag(String tag) {
		this.tag = tag;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	
	@Override
	public String toString() {
		return "AudioPlugin [visiblename=" + visibleName + ", filename=" + fileName + ", vst=" + vst + ", au=" + au
				+ ", aax=" + aax + ", tag=" + tag + ", comments=" + comments + "]";
	}
	
	
	
}
