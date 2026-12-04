package main;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.SwingConstants;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainGUI extends JFrame {

	private JPanel pane;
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
	private JButton deleteBtn;
	private JButton exitBtn;
	private JList<DatabasePlugin> guiList;
	private DefaultListModel<DatabasePlugin> plugins;
	private String currentTag = "Untagged";
	private DatabasePlugin editingPlugin = null;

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

		String[] tagOptions = { "Untagged", "Compressor", "EQ" };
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
				if (!visName.getText().equals("") && !fileName.getText().equals("")) {
					addPlugin(visName.getText(), fileName.getText(), currentTag);
					visName.setText("");
					fileName.setText("");
					tag.setSelectedIndex(0);
					currentTag = "Untagged";
				}
			}
		});
		addBtn.setBounds(800, 75, 150, 30);
		pane.add(addBtn);

		editBtn = new JButton("Edit Plugin");
		editBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!guiList.isSelectionEmpty()) {
					editingPlugin = plugins.getElementAt(guiList.getSelectedIndex());
					hideForEdit();
					visName.setText(editingPlugin.getVisibleName());
					fileName.setText(editingPlugin.getFilename());
					tag.setSelectedItem(editingPlugin.getTag());
				}
			}
		});
		editBtn.setBounds(800, 125, 150, 30);
		pane.add(editBtn);

		saveBtn = new JButton("Save Edits");
		saveBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				editingPlugin.setVisibleName(visName.getText());
				editingPlugin.setFileName(fileName.getText());
				editingPlugin.setTag((String) tag.getSelectedItem());
				unhideForEdit();
				editingPlugin = null;
				visName.setText("");
				fileName.setText("");
				tag.setSelectedIndex(0);
				currentTag = "Untagged";
			}
		});

		saveBtn.setBounds(800, 75, 150, 30);
		pane.add(saveBtn);
		saveBtn.hide();

		cancelBtn = new JButton("Cancel");
		cancelBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				unhideForEdit();
				editingPlugin = null;
				visName.setText("");
				fileName.setText("");
				tag.setSelectedIndex(0);
				currentTag = "";

			}
		});
		cancelBtn.setBounds(800, 125, 150, 30);
		pane.add(cancelBtn);
		cancelBtn.hide();

		deleteBtn = new JButton("Delete Plugin");
		deleteBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!guiList.isSelectionEmpty()) {
					deletePlugin(guiList.getSelectedIndex());
				}
			}
		});
		deleteBtn.setBounds(800, 175, 150, 30);
		pane.add(deleteBtn);

		exitBtn = new JButton("Exit");
		exitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(ABORT);
			}
		});
		exitBtn.setBounds(800, 225, 150, 30);
		pane.add(exitBtn);


		guiList = new JList<DatabasePlugin>();
		plugins = new DefaultListModel<DatabasePlugin>();
		guiList.setModel(plugins);
		guiList.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(guiList);
		scrollPane.setBounds(50, 75, 720, 350);

		pane.add(scrollPane);

		loadPlugins();

	}

	public void loadPlugins() {
		plugins = new DefaultListModel<DatabasePlugin>();
		// add actual file later on
		guiList.setModel(plugins);
	}

	public void addPlugin(String visibleName, String fileName, String tag) {
		DatabasePlugin temp = new DatabasePlugin(visibleName, fileName, tag);
		plugins.addElement(temp);
	}

	public void deletePlugin(int index) {
		plugins.removeElementAt(index);
	}

	public void hideForEdit() {
		addBtn.hide();
		editBtn.hide();
		deleteBtn.hide();
		exitBtn.hide();
		saveBtn.show();
		cancelBtn.show();
	}

	public void unhideForEdit() {
		addBtn.show();
		editBtn.show();
		deleteBtn.show();
		exitBtn.show();
		saveBtn.hide();
		cancelBtn.hide();
	}

}
