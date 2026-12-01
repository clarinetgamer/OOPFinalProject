package main;

public class AudioPlugin {
	private String visiblename;
	private String filename;
	public boolean vst; //if a plugin is ONLY a VST that means it is definitively a VSTi exclusively and not also an Audio Effect like most VSTi's are
	public boolean au;
	public boolean aax;
	private String tag; // Come up with tag list options
	private String comments; 
	
	public AudioPlugin(String filename) {
		this.filename = filename;
		this.visiblename = filename;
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
