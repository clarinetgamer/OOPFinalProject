package main;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;

public class editPluginGUI extends JDialog {
	private AudioPlugin plugin;
	private JTextField nameText;
	private JTextField fileNameText;
	private JTextField commentText;
	private JComboBox tag;
	private JLabel tagLabel;
	private JLabel nameLabel;
	private JLabel fileNameLabel;
	private JLabel commentLabel;
	private JPanel panel;
	private JButton submitButton; 
	
	
	
	public editPluginGUI(Window owner , AudioPlugin plugin) {
		super(owner, "Edit Plugin", ModalityType.APPLICATION_MODAL);
        this.plugin = plugin;

        setLayout(new BorderLayout());
		
		panel = new JPanel();
		getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		nameLabel = new JLabel("Enter Name:");
		panel.add(nameLabel);
		
		nameText = new JTextField(plugin.getVisibleName());
		panel.add(nameText);
		nameText.setColumns(10);
		
		fileNameLabel = new JLabel("File Name:");
		panel.add(fileNameLabel);
		
		fileNameText = new JTextField(plugin.getFileName());
		fileNameText.setEditable(false);
		panel.add(fileNameText);
		
		tagLabel = new JLabel("Enter Tag:");
		panel.add(tagLabel);
		
		tag = new JComboBox(PluginManager.tagOptions);
		tag.setBounds(620, 31, 150, 30);
		panel.add(tag);
		
		commentLabel = new JLabel("Enter Comment:");
		panel.add(commentLabel);
		
		commentText = new JTextField(plugin.getComments());
		panel.add(commentText);
		commentText.setColumns(10);
		
		submitButton = new JButton("Submit");
		panel.add(submitButton);
		submitButton.addActionListener(e -> edit(plugin));
		setResizable(false);
		setBounds(200, 200, 970, 480);
		setTitle("Edit Plugin");
	}
	
	private void edit(AudioPlugin plugin) {
		PluginManager.editPlugin(nameText.getText().trim(), (String) tag.getSelectedItem(),commentText.getText().trim(), plugin);
        setVisible(false);
	}
	


}
