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

	
	public static ArrayList<AudioPlugin> getUntaggedPlugins() {
		ArrayList<AudioPlugin> temp = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        if (p.getTag().equals("untagged")) {
	            temp.add(p);
	        }
	    }
	    return temp;
	}
	
	

	
	//this section is very repetitive so some better search method seems better.
	// in order to be able to simultaneously search by name, tag, and compatibility it checks all of them in one function.
	public static ArrayList<AudioPlugin> searchAbleton(String name, String tag) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        if (name!=null&&!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (tag!=null&&!"all".equals(tag) && !tag.equals(p.getTag())) {
	            continue;
	        }
	        if (!p.au && !p.vst) {
	            continue;
	        }
	        result.add(p);
	    }
	    return result;
	}
	
	public static ArrayList<AudioPlugin> searchLogic(String name, String tag) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        if (name!=null&&!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (tag!=null&&!"all".equals(tag) && !tag.equals(p.getTag())) {
	            continue;
	        }
	        if (!p.au) {
	            continue;
	        }
	        result.add(p);
	    }
	    return result;
	}
	public static ArrayList<AudioPlugin> search(String query, String tag, String searchType) {
	    if (searchType.equals("Ableton Compatible")) {
	        return searchAbleton(query, tag);
	    } else if (searchType.equals("Logic Compatible")) {
	        return searchLogic(query, tag);
	    } else if (searchType.equals("ProTools Compatible")) {
	        return searchProTools(query, tag);
	    } else {
	        return search(query, tag);
	    }
	}
	
	public static ArrayList<AudioPlugin> searchProTools(String name, String tag) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
	    for (AudioPlugin p : plugins.values()) {
	        if (name!=null&&!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (tag!=null&&!"all".equals(tag) && !tag.equals(p.getTag())) {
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
	        if (name!=null&&!p.getVisiblename().toLowerCase().contains(name.toLowerCase())) {
	            continue;
	        }
	        if (tag!=null&&!"all".equals(tag) && !tag.equals(p.getTag())) {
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
