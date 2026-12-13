package main;

import java.io.Serializable;

public class AudioPlugin implements Serializable {
	private String visibleName;
	private String fileName;
	private boolean vst; 
	private boolean au; 
	private boolean aax; 
	private String tag; // Come up with tag list options to pull from ***
	private String comments; 
	
	public AudioPlugin(String filename, String visname) {
		this.fileName = filename;
		this.visibleName = visname;
		this.vst = false;
		this.au = false;
		this.aax = false;
		this.tag = "Untagged";
		this.comments = "";
	}
	
	public boolean isVst() {
		return vst;
	}

	public void setVst(boolean vst) {
		this.vst = vst;
	}

	public boolean isAu() {
		return au;
	}

	public void setAu(boolean au) {
		this.au = au;
	}

	public boolean isAax() {
		return aax;
	}

	public void setAax(boolean aax) {
		this.aax = aax;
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
		String name;
		String com;
		if(visibleName.length()< 40) {
			name = visibleName;
		} else {
			name = visibleName.substring(0, 37)+"...";
		}
		if(comments.length()< 40) {
			com = comments;
		} else {
			com = comments.substring(0, 31)+"...";
		}
		
		return String.format("%-40s %-20s %-34s", name, "|  "+tag, "|  "+com);
	}
	
	
	
}
