package main;
import javax.swing.*;
import java.awt.*;


public class mainGUI extends JFrame{
	private JPanel panel;
	private JButton browseButton;
	private JButton searchButton;
	private JButton tagButton;
	

	public mainGUI() {
		
		panel = new JPanel();
		getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //needed for saving
		
		browseButton = new JButton("Browse Plugins");
		panel.add(browseButton);
		
		browseButton.addActionListener(e->{
			SwingUtilities.invokeLater(() -> new browsePluginsGUI());
		});
		
		
		searchButton = new JButton("Search Plugins");
		panel.add(searchButton);
		
		searchButton.addActionListener(e->{
			SwingUtilities.invokeLater(() -> new searchPluginsGUI());
		});
		
		
		tagButton = new JButton("Tag Untagged Plugins");
		panel.add(tagButton);
		
		tagButton.addActionListener(e->{
			SwingUtilities.invokeLater(() -> new tagGUI());
		});
		
		setResizable(false);
		setBounds(600, 400, 200, 150);
		setTitle("Plugin Manager");
        setVisible(true);
		
	}
	
	
	

}
