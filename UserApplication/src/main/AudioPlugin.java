package main;

public class AudioPlugin {
	private String visiblename;
	private String filename;
	public boolean vst;
	public boolean au;
	public boolean aax;
	private String tag; // Come up with tag list
	private String comments; // Come up with tag list
	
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
	
}
