package main;

import java.util.ArrayList;
import java.util.HashMap;

public class PluginManager {
	public static HashMap<String, AudioPlugin> plugins= new HashMap<String, AudioPlugin>();;
	
	public static ArrayList<AudioPlugin> getAllPlugins(){
		ArrayList<AudioPlugin> temp = new ArrayList<AudioPlugin>();
		for(AudioPlugin p: plugins.values()) {
				temp.add(p);
		}
		return temp;
	}
	public static ArrayList<AudioPlugin> getAbletonCompatible(){
		ArrayList<AudioPlugin> temp = new ArrayList<AudioPlugin>();
		for(AudioPlugin p: plugins.values()) {
			if(p.vst || p.au) {
				temp.add(p);
			}
		}
		return temp;
	}
	
	public static ArrayList<AudioPlugin> getLogicCompatible(){
		ArrayList<AudioPlugin> temp = new ArrayList<AudioPlugin>();
		for(AudioPlugin p: plugins.values()) {
			if(p.au) {
				temp.add(p);
			}
		}
		return temp;
	}
	
	public static ArrayList<AudioPlugin> getProToolsCompatible(){
		ArrayList<AudioPlugin> temp = new ArrayList<AudioPlugin>();
		for(AudioPlugin p: plugins.values()) {
			if(p.au) {
				temp.add(p);
			}
		}
		return temp;
	}
	public static ArrayList<AudioPlugin> getPluginsByTag(String tag, ArrayList<AudioPlugin> input){
		ArrayList<AudioPlugin> temp = new ArrayList<AudioPlugin>();
		for(AudioPlugin p: input) {
			if(p.getTag().equals(tag)) {
				temp.add(p);
			}
		}
		return temp;
	}
	
	public static void editPlugin(String visibleName, String tag, AudioPlugin plugin) {
		plugin.setVisiblename(visibleName);
		plugin.setTag(tag);
		
	}
}
