package main;

import java.io.Serializable;

public class AudioPlugin implements Serializable {
	private String visiblename;
	private String filename;
	public boolean vst; 
	public boolean au; 
	public boolean aax; 
	private String tag; // Come up with tag list options to pull from ***
	private String comments; 
	
	public AudioPlugin(String filename, String visname) {
		this.filename = filename;
		this.visiblename = visname;
		this.vst = false;
		this.au = false;
		this.aax = false;
		this.tag = "untagged";
		this.comments = "";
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
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	
	@Override
	public String toString() {
		return "AudioPlugin [visiblename=" + visiblename + ", filename=" + filename + ", vst=" + vst + ", au=" + au
				+ ", aax=" + aax + ", tag=" + tag + ", comments=" + comments + "]";
	}
	
	
	
}
