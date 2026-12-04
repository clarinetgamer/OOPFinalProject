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
	
	
	
	//this section is very repetitive so some better search method seems better. 
	public static ArrayList<AudioPlugin> searchAbletonLogic(String name, String tag) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        if (!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (!"all".equals(tag) && !tag.equals(p.getTag())) {
	            continue;
	        }
	        if (!p.au && !p.vst) {
	            continue;
	        }
	        result.add(p);
	    }
	    return result;
	}
	public static ArrayList<AudioPlugin> searchProTools(String name, String tag) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        if (!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (!"all".equals(tag) && !tag.equals(p.getTag())) {
	            continue;
	        }
	        if (!p.aax) {
	            continue;
	        }
	        result.add(p);
	    }
	    return result;
	}
	public static ArrayList<AudioPlugin> search(String name, String tag) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
		for (AudioPlugin p : plugins.values()) {
	        if (!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (!"all".equals(tag) && !tag.equals(p.getTag())) {
	            continue;
	        }

	        result.add(p);
	    }
	    return result;
	}
	

	
	public static ArrayList<String> getDistinctTags() {
		ArrayList<String> tags = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        String tag = p.getTag();
	        if (tag != null && !tags.contains(tag)) {
	            tags.add(tag);
	        }
	    }
	    return tags;
	}

	    

	
	public static void editPlugin(String visibleName, String tag, AudioPlugin plugin) {
		plugin.setVisiblename(visibleName);
		plugin.setTag(tag);
		
	}
}
