package main;

import java.util.ArrayList;
import java.util.HashMap;

public class PluginManager {
	public static HashMap<String, AudioPlugin> plugins;
	public static HashMap<String, DatabasePlugin> database;

	public static String[] tagOptions = { "Untagged", "MIDI Instrument", "Sampler", "EQ", "Dynamics", "Reverb",
			"Saturation", "Modulation", "Pitch Shift", "Noise Reduction", "Metering", "Imaging", "Amps/Pedals", "Utility", "Other" };

	public static ArrayList<AudioPlugin> getUntaggedPlugins() {
		ArrayList<AudioPlugin> temp = new ArrayList<>();
		for (AudioPlugin p : plugins.values()) {
			if (p.getTag().equals("Untagged")) {
				temp.add(p);
			}
		}
		return temp;
	}

	public static ArrayList<AudioPlugin> search(String name, String tag, String searchType) {
		ArrayList<AudioPlugin> result = new ArrayList<>();
		if (!searchType.equals("Show All")) {
			for (AudioPlugin p : plugins.values()) {
				if (name!=null && !p.getVisibleName().toLowerCase().contains(name.toLowerCase())) {
					continue;
				}
				if (tag != null && !"Show All".equals(tag) && !tag.equals(p.getTag())) {
					continue;
				}
				if (searchType.equals("Ableton")) {
					if (!p.au && !p.vst) {
						continue;
					}
				} else if (searchType.equals("Logic")) {
					if (!p.au) {
						continue;
					}

				} else if (searchType.equals("ProTools")) {
					if (!p.aax) {
						continue;
					}
				}
				result.add(p);
			}
		} else {
			for (AudioPlugin p : plugins.values()) {
				if (name != null && !p.getVisibleName().toLowerCase().contains(name.toLowerCase())) {
					continue;
				}
				if (tag != null && !"Show All".equals(tag) && !tag.equals(p.getTag())) {
					continue;
				}

				result.add(p);
			}
		}
		return result;
	}

	public static void editPlugin(String visibleName, String tag, String comments, AudioPlugin plugin) {
		plugin.setVisibleName(visibleName);
		plugin.setTag(tag);
		plugin.setComments(comments);

	}
}
