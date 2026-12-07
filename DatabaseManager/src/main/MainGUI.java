package main;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import com.google.gson.Gson;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainGUI extends JFrame {
	
	//Java Swing Elements
	private JPanel pane;
	private JScrollPane scrollPane;

	private JLabel visLbl;
	private JLabel fileLbl;
	private JLabel tagLbl;
	
	private JTextField visName;
	private JTextField fileName;
	
	private JComboBox tag;
	
	private JButton addBtn;
	private JButton editBtn;
	private JButton saveBtn;
	private JButton cancelBtn;
	private JButton cancelSBtn;
	private JButton enterSBtn;
	private JButton searchBtn;
	private JButton deleteBtn;
	private JButton exitBtn;
	
	private JList<DatabasePlugin> guiList;
	private DefaultListModel<DatabasePlugin> plugins; 
	
	//Declare temp vars
	private String currentTag = "Untagged";
	private DatabasePlugin editingPlugin = null;
	
	//Needed for json conversion
	private Gson gson = new Gson();
	
	//Same array from other program
	public static String[] tagOptions = { "Untagged", "MIDI Instrument", "Sampler", "EQ", "Dynamics", "Reverb",
			"Saturation", "Modulation", "Pitch Shift", "Noise Reduction", "Metering", "Imaging", "Amps/Pedals", "Utility", "Other" };

	public MainGUI() {

		pane = new JPanel();
		pane.setLayout(null);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setBounds(200, 200, 970, 480);
		setContentPane(pane);
		setTitle("Database Manager");

		visLbl = new JLabel("Visible Name", SwingConstants.CENTER);
		visLbl.setBounds(50, 10, 265, 20);
		pane.add(visLbl);

		visName = new JTextField();
		visName.setBounds(50, 30, 265, 30);
		pane.add(visName);

		fileLbl = new JLabel("File Name", SwingConstants.CENTER);
		fileLbl.setBounds(335, 10, 265, 20);
		pane.add(fileLbl);

		fileName = new JTextField();
		fileName.setBounds(335, 30, 265, 30);
		pane.add(fileName);

		tagLbl = new JLabel("Tag", SwingConstants.CENTER);
		tagLbl.setBounds(620, 10, 150, 20);
		pane.add(tagLbl);

		tag = new JComboBox(tagOptions);
		tag.setBounds(620, 31, 150, 30);
		tag.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentTag = (String) tag.getSelectedItem();
			}
		});
		pane.add(tag);

		addBtn = new JButton("Add Plugin");
		addBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addPlugin(visName.getText(), fileName.getText(), currentTag);
			}
		});
		addBtn.setBounds(800, 75, 150, 30);
		pane.add(addBtn);

		enterSBtn = new JButton("Search");
		enterSBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				enterSearch(fileName.getText());
			}
		});
		enterSBtn.setBounds(800, 75, 150, 30);
		pane.add(enterSBtn);
		enterSBtn.hide();

		editBtn = new JButton("Edit Plugin");
		editBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!guiList.isSelectionEmpty()) {
					editPlugin(guiList.getSelectedIndex());
				}
			}
		});
		editBtn.setBounds(800, 125, 150, 30);
		pane.add(editBtn);

		saveBtn = new JButton("Save Edits");
		saveBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveEdits(visName.getText(),fileName.getText(),(String) tag.getSelectedItem());
			}
		});

		saveBtn.setBounds(800, 75, 150, 30);
		pane.add(saveBtn);
		saveBtn.hide();

		cancelBtn = new JButton("Cancel");
		cancelBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelEdit();
			}
		});
		cancelBtn.setBounds(800, 125, 150, 30);
		pane.add(cancelBtn);
		cancelBtn.hide();

		cancelSBtn = new JButton("Cancel Search");
		cancelSBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelEdit();
			}
		});
		cancelSBtn.setBounds(800, 175, 150, 30);
		pane.add(cancelSBtn);
		cancelSBtn.hide();

		searchBtn = new JButton("Search For Plugin");
		searchBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showSearch();
			}
		});
		searchBtn.setBounds(800, 175, 150, 30);
		pane.add(searchBtn);

		deleteBtn = new JButton("Delete Plugin");
		deleteBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!guiList.isSelectionEmpty()) {
					deletePlugin(guiList.getSelectedIndex());
				}
			}
		});
		deleteBtn.setBounds(800, 225, 150, 30);
		pane.add(deleteBtn);

		exitBtn = new JButton("Exit");
		exitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				exportPlugins();
				System.exit(ABORT);
			}
		});
		exitBtn.setBounds(800, 275, 150, 30);
		pane.add(exitBtn);

		guiList = new JList<DatabasePlugin>();
		plugins = new DefaultListModel<DatabasePlugin>();
		guiList.setModel(plugins);
		guiList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		guiList.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		scrollPane = new JScrollPane(guiList);
		scrollPane.setBounds(50, 75, 720, 350);

		pane.add(scrollPane);

		loadPlugins();
		show();

	}

	
	// IO Functions
	public void loadPlugins() {
		try (FileReader reader = new FileReader(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject/data.json")){ 
			DatabasePlugin[] in = gson.fromJson(reader, DatabasePlugin[].class);
			plugins = new DefaultListModel<DatabasePlugin>();
			for (int i = 0; i < in.length; i ++) {
				plugins.addElement(in[i]);
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			File directory = new File(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject");
			boolean directoryCreated = directory.mkdir();
			plugins = new DefaultListModel<DatabasePlugin>();
		}
		guiList.setModel(plugins);
	}
	
	public void exportPlugins() {
		DatabasePlugin[] save = new DatabasePlugin[plugins.getSize()];
		for(int i = 0; i < plugins.getSize(); i ++) {
			save[i]=plugins.getElementAt(i);
		}
		try (FileWriter writer = new FileWriter(System.getProperty("user.home")+"/Library/Application Support/OOPNYUProject/data.json")){
			gson.toJson(save, writer);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
	}
	
	//Button Functions
	public void addPlugin(String visibleName, String fileName, String tag) {
		if (!this.visName.getText().equals("") && !this.fileName.getText().equals("")) {
			boolean dupe = false;
			for (int i = 0; i < plugins.getSize(); i++) {
				DatabasePlugin p = plugins.getElementAt(i);
				if (p.getFilename().equals(fileName)) {
					dupe = true;
					p.setVisibleName(visibleName);
					p.setTag(tag);
					guiList.updateUI();
				}
			}
			if (!dupe) {
				DatabasePlugin temp = new DatabasePlugin(visibleName, fileName, tag);
				addPluginToList(temp);
			}
			this.visName.setText("");
			this.fileName.setText("");
			this.tag.setSelectedIndex(0);
			currentTag = "Untagged";
		}
	}
	
	public void addPluginToList(DatabasePlugin p) {
		plugins.addElement(p);

	}

	public void deletePlugin(int index) {
		plugins.removeElementAt(index);
	}

	public void editPlugin(int elementIndex) {
		editingPlugin = guiList.getModel().getElementAt(elementIndex);
		hideForEdit();
		guiList.setEnabled(false);
		fileName.setEditable(false);
		visName.setText(editingPlugin.getVisibleName());
		fileName.setText(editingPlugin.getFilename());
		tag.setSelectedItem(editingPlugin.getTag());
	}

	public void cancelEdit() {
		unhideForEdit();
		guiList.setEnabled(true);
		fileName.setEditable(true);
		editingPlugin = null;
		visName.setText("");
		fileName.setText("");
		tag.setSelectedIndex(0);
		currentTag = "";
		guiList.setModel(plugins);

	}

	public void saveEdits(String name, String fname, String tag) {
		editingPlugin.setVisibleName(name);
		editingPlugin.setFileName(fname);
		editingPlugin.setTag(tag);
		unhideForEdit();
		guiList.setEnabled(true);
		fileName.setEditable(true);
		editingPlugin = null;
		visName.setText("");
		fileName.setText("");
		this.tag.setSelectedIndex(0);
		currentTag = "Untagged";
		guiList.setModel(plugins);

	}

	public void enterSearch(String search) {
		DefaultListModel results = new DefaultListModel<DatabasePlugin>();
		for (int i = 0; i < plugins.getSize(); i++) {
			DatabasePlugin p = plugins.getElementAt(i);
			if (p.getFilename().toLowerCase().contains(search.toLowerCase())) {
				results.addElement(p);
			}
		}
		guiList.setModel(results);	
	}

	public void cancelSearch() {
		unhideForSearch();
		fileName.setText("");
		guiList.setModel(plugins);
	}
	
	//visibility functions
	public void hideForEdit() {
		unhideForSearch();
		addBtn.hide();
		editBtn.hide();
		deleteBtn.hide();
		searchBtn.hide();
		exitBtn.hide();
		saveBtn.show();
		cancelBtn.show();
		cancelSBtn.hide();
		enterSBtn.hide();

	}

	public void unhideForEdit() {
		addBtn.show();
		editBtn.show();
		deleteBtn.show();
		searchBtn.show();
		exitBtn.show();
		saveBtn.hide();
		cancelBtn.hide();
		cancelSBtn.show();
		enterSBtn.show();
		unhideForSearch();
	}
	
	public void hideForSearch() {
		addBtn.hide();
		searchBtn.hide();
		cancelSBtn.show();
		enterSBtn.show();
		visName.hide();
		tag.hide();
		visLbl.hide();
		tagLbl.hide();
	}

	public void unhideForSearch() {
		addBtn.show();
		searchBtn.show();
		cancelSBtn.hide();
		enterSBtn.hide();
		visName.show();
		tag.show();
		visLbl.show();
		tagLbl.show();
	}

	public void showSearch() {
		hideForSearch();
		fileName.setText("");
	}

}
