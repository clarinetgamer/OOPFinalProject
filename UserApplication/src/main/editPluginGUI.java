package main;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Window;

public class editPluginGUI extends JDialog {
	private AudioPlugin plugin;
	private JTextField txtName;
	private JTextField txtTag;
	private JLabel lblTag;
	private JLabel lblName;
	private JPanel panel;
	private JButton btnSubmit; 
	
	
	
	public editPluginGUI(Window owner , AudioPlugin plugin) {
		super(owner, "Edit Plugin", ModalityType.APPLICATION_MODAL);
        this.plugin = plugin;

        setLayout(new BorderLayout());
		
		panel = new JPanel();
		getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		lblName = new JLabel("Enter Name:");
		panel.add(lblName);
		
		txtName = new JTextField(plugin.getVisiblename());
		panel.add(txtName);
		txtName.setColumns(10);
		
		lblTag = new JLabel("Enter Tag:");
		panel.add(lblTag);
		
		txtTag = new JTextField(plugin.getTag());
		panel.add(txtTag);
		txtTag.setColumns(10);
		
		btnSubmit = new JButton("Submit");
		panel.add(btnSubmit);
		btnSubmit.addActionListener(e -> edit(plugin));
		setSize(400, 200);
	}
	
	private void edit(AudioPlugin plugin) {
		PluginManager.editPlugin(txtName.getText().trim(), txtTag.getText().trim(), plugin);
        dispose();
	}
	


}
