package main;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;

public class EditPluginGUI extends JFrame {
	private JPanel panel;
	
	private JLabel fileNameLbl;
	private JLabel fileNameDisplayLbl;
	private JLabel tagLbl;
	private JLabel nameLbl;
	private JLabel commentLbl;
	private JLabel curTagLbl;
	private JLabel curNameLbl;
	private JLabel curCommentLbl;
	private JLabel curDisplayTagLbl;
	private JLabel curDisplayNameLbl;
	private JLabel curDisplayCommentLbl;

	private JTextField nameText;
	private JTextField commentText;
	
	private JComboBox tagBox;

	private JButton submitButton; 
	
	private PluginManager PluginManager;
	
	private JFrame parentFrame;

	private AudioPlugin plugin;
	
	public EditPluginGUI(JFrame parentFrame, AudioPlugin plugin, PluginManager PluginManager) {
		this.PluginManager = PluginManager;
		this.parentFrame = parentFrame;
		this.plugin = plugin;
		
		panel = new JPanel();
		panel.setLayout(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 970, 480);
		setTitle("Edit Plugin");
		setContentPane(panel);
		
		fileNameLbl = new JLabel("Editing File:  ");
		fileNameLbl.setBounds(335, 25, 150, 30);
		panel.add(fileNameLbl);
		
		fileNameDisplayLbl = new JLabel(plugin.getFileName());
		fileNameDisplayLbl.setBounds(485, 25, 150, 30);
		panel.add(fileNameDisplayLbl);
				
		nameLbl = new JLabel("Enter Name:");
		nameLbl.setBounds(550, 75, 150, 30);
		panel.add(nameLbl);
		
		nameText = new JTextField(plugin.getVisibleName());
		nameText.setBounds(700, 75, 200, 30);
		panel.add(nameText);
		nameText.setColumns(10);
		
		
		tagLbl = new JLabel("Enter Tag:");
		tagLbl.setBounds(550, 150, 150, 30);
		panel.add(tagLbl);
		
		tagBox = new JComboBox(PluginManager.getTagOptions());
		tagBox.setSelectedItem(plugin.getTag());
		tagBox.setBounds(700, 150, 200, 30);
		panel.add(tagBox);
		
		commentLbl = new JLabel("Enter Comment:");
		commentLbl.setBounds(550, 225, 150, 30);
		panel.add(commentLbl);
		
		commentText = new JTextField(plugin.getComments());
		commentText.setBounds(700, 225, 200, 30);
		panel.add(commentText);
		commentText.setColumns(10);
		
		curNameLbl = new JLabel("Current Name:");
		curNameLbl.setBounds(70, 75, 150, 30);
		panel.add(curNameLbl);
		
		curDisplayNameLbl = new JLabel(plugin.getVisibleName());
		curDisplayNameLbl.setBounds(220, 75, 200, 30);
		panel.add(curDisplayNameLbl);		
		
		curTagLbl = new JLabel("Current Tag:");
		curTagLbl.setBounds(70, 150, 150, 30);
		panel.add(curTagLbl);
		
		curDisplayTagLbl = new JLabel(plugin.getTag());
		curDisplayTagLbl.setBounds(220, 150, 200, 30);
		panel.add(curDisplayTagLbl);
		
		curCommentLbl = new JLabel("Current Comment:");
		curCommentLbl.setBounds(70, 225, 150, 30);
		panel.add(curCommentLbl);
		
		curDisplayCommentLbl = new JLabel(plugin.getComments());
		curDisplayCommentLbl.setBounds(220, 225, 200, 30);
		panel.add(curDisplayCommentLbl);
		
		submitButton = new JButton("Submit Changes");
		submitButton.setBounds(410, 325, 150, 30);
		panel.add(submitButton);
		submitButton.addActionListener(e -> {
			edit(plugin);
			parentFrame.show();
	        parentFrame.setBounds(getBounds());
			dispose();
			});
		parentFrame.hide();
		show();
	}
	
	private void edit(AudioPlugin plugin) {
		PluginManager.editPlugin(nameText.getText().trim(), (String) tagBox.getSelectedItem(),commentText.getText().trim(), plugin);
	}
	


}
