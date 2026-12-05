package main;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;

public class editPluginGUI extends JDialog {
	private AudioPlugin plugin;
	private JTextField nameText;
	private JTextField tagText;
	private JLabel tagLabel;
	private JLabel nameLabel;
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
		
		tagLabel = new JLabel("Enter Tag:");
		panel.add(tagLabel);
		
		tagText = new JTextField(plugin.getTag());
		panel.add(tagText);
		tagText.setColumns(10);
		
		submitButton = new JButton("Submit");
		panel.add(submitButton);
		submitButton.addActionListener(e -> edit(plugin));
		setResizable(false);
		setBounds(200, 200, 400, 200);
	}
	
	private void edit(AudioPlugin plugin) {
		PluginManager.editPlugin(nameText.getText().trim(), tagText.getText().trim(), plugin);
        setVisible(false);
	}
	


}
