package main;

import java.util.ArrayList;
import java.util.HashMap;

public class PluginManager {
	public PluginManager() {}
	
	private  HashMap<String, AudioPlugin> plugins;

	private  String[] tagOptions = { "Untagged", "MIDI Instrument", "Sampler", "EQ", "Dynamics", "Reverb",
			"Saturation", "Modulation", "Pitch Shift", "Noise Reduction", "Metering", "Imaging", "Amps/Pedals",
			"Utility", "Other" };
	
	public HashMap<String, AudioPlugin> getPlugins() {
		return plugins;
	}
	
	public void setPlugins(HashMap<String, AudioPlugin> newPlugins) {
		 plugins = newPlugins;
	}
	
	public String[] getTagOptions() {
		return tagOptions;
	}

	public  ArrayList<AudioPlugin> getUntaggedPlugins() {
		ArrayList<AudioPlugin> temp = new ArrayList<>();
		for (AudioPlugin p : plugins.values()) {
			if (p.getTag().equals("Untagged")) {
				temp.add(p);
			}
		}
		return temp;
	}

	public  ArrayList<AudioPlugin> search(String name, String tag, String searchType) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
		for (AudioPlugin p : plugins.values()) {
			if (name != null && !p.getVisibleName().toLowerCase().contains(name.toLowerCase())) {
				continue;
			}
			if (filter(p, tag, searchType)) {
				continue;
			}
			result.add(p);
		}
		return result;
	}

	public  boolean filter(AudioPlugin p, String tag, String searchType) {
		boolean tagBool = false;
		boolean compBool = false;
		if (tag != null && !"Show All".equals(tag) && !tag.equals(p.getTag())) {
			tagBool = true;
		}

		if (searchType.equals("Ableton")) {
			if (!p.isAu() && !p.isVst()) {
				compBool = true;
			}
		} else if (searchType.equals("Logic")) {
			if (!p.isAu()) {
				compBool = true;
			}

		} else if (searchType.equals("ProTools")) {
			if (!p.isAax()) {
				compBool = true;
			}
		}

		return tagBool || compBool;
	}

	public  void editPlugin(String visibleName, String tag, String comments, AudioPlugin plugin) {
		plugin.setVisibleName(visibleName);
		plugin.setTag(tag);
		plugin.setComments(comments);

	}
}
