package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;

public class browsePluginsGUI extends JFrame {
	private JList<AudioPlugin> pluginList;
	private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
	private JComboBox tagBox;
	private JLabel searchLabel;
	private JLabel visNameLabel;
	private JLabel comLabel;
	private JComboBox searchTypeBox;
	private JPanel panel;
	private JButton editButton;
	private JScrollPane scrollPane;
	private JLabel tagLabel;
	private JLabel tagSidebarLabel;
	private JButton cancelButton;

	public browsePluginsGUI(JFrame parentFrame) {
		
		
		panel = new JPanel();
		panel.setLayout(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 970, 480);
		setVisible(true);
		setTitle("Browse Plugins");
		setContentPane(panel);

		pluginList = new JList<>(listModel);
		pluginList.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		pluginList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		scrollPane = new JScrollPane();
		scrollPane.setViewportView(pluginList);
		scrollPane.setBounds(50, 50, 720, 375);
		panel.add(scrollPane);

		visNameLabel = new JLabel("Name");
		visNameLabel.setBounds(50, 20, 265, 30);
		panel.add(visNameLabel);

		tagLabel = new JLabel("Tag");
		tagLabel.setBounds(350, 20, 265, 30);
		panel.add(tagLabel);

		comLabel = new JLabel("Comments");
		comLabel.setBounds(500, 20, 265, 30);
		panel.add(comLabel);

		searchLabel = new JLabel("Compatable With", SwingConstants.CENTER);
		searchLabel.setBounds(800, 50, 150, 30);
		panel.add(searchLabel);

		searchTypeBox = new JComboBox();
		searchTypeBox.addItem("Show All");
		searchTypeBox.addItem("Ableton");
		searchTypeBox.addItem("Logic");
		searchTypeBox.addItem("ProTools");
		searchTypeBox.addActionListener(e -> displayPlugins());
		searchTypeBox.setBounds(800, 75, 150, 30);
		panel.add(searchTypeBox);

		tagSidebarLabel = new JLabel("Tag", SwingConstants.CENTER);
		tagSidebarLabel.setBounds(800, 100, 150, 30);
		panel.add(tagSidebarLabel);

		tagBox = new JComboBox();
		tagBox.addItem("Show All");
		for (String s : PluginManager.tagOptions) {
			tagBox.addItem(s);
		}
		tagBox.addActionListener(e -> displayPlugins());
		tagBox.setBounds(800, 125, 150, 30);
		panel.add(tagBox);

		editButton = new JButton("Edit Plugin");
		editButton.setBounds(800, 175, 150, 30);
		editButton.addActionListener(e -> editPlugin());
		panel.add(editButton);

		cancelButton = new JButton("Back To Menu");
		cancelButton.setBounds(800, 225, 150, 30);
		cancelButton.addActionListener(e -> {
			parentFrame.setBounds(getBounds());
			parentFrame.show();
			hide();
			}); 
		panel.add(cancelButton);

		displayPlugins();
		hide();

	}

	private void editPlugin() {
		AudioPlugin current = pluginList.getSelectedValue();
		if (current == null) {
			return;
		}
		new editPluginGUI(this, current).setVisible(true);
	}

	private void displayPlugins() {
		String query = null;
		String selectedTag = (String) tagBox.getSelectedItem();
		String searchType = (String) searchTypeBox.getSelectedItem();

		listModel.clear();

		for (AudioPlugin p : searchPlugin(query, selectedTag, searchType)) {
			listModel.addElement(p);
		}
	}

	private ArrayList<AudioPlugin> searchPlugin(String name, String tag, String searchType) {
		return PluginManager.search(name, tag, searchType);
	}

}
