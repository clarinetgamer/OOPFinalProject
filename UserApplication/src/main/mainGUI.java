package main;
import javax.swing.*;
import java.awt.*;


public class mainGUI extends JFrame{
	private JPanel panel;
	private JButton browseButton;
	private JButton searchButton;
	private JButton tagButton;
	private JFrame browseFrame;
	private JFrame searchFrame;
	private JFrame tagFrame;

	

	public mainGUI() {
		
		panel = new JPanel();
		getContentPane().add(panel, BorderLayout.CENTER);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //needed for saving
	
		
		browseButton = new JButton("Browse Plugins");
		panel.add(browseButton);
		
		browseButton.addActionListener(e->{
			browseFrame.setBounds(getBounds());
			browseFrame.show();
			hide();
		});
	
		
		
		searchButton = new JButton("Search Plugins");
		panel.add(searchButton);
		
		searchButton.addActionListener(e->{
			searchFrame.setBounds(getBounds());
			searchFrame.show();
			hide();
		});
		
		
		
		tagButton = new JButton("Tag Untagged Plugins");
		panel.add(tagButton);
		
		tagButton.addActionListener(e-> {
			tagFrame.setBounds(getBounds());
			tagFrame.show();
			hide();
		});
	
		
		setResizable(false);
		setBounds(200, 200, 970, 480);
		setTitle("Plugin Manager");
        setVisible(true);
        
		browseFrame = new browsePluginsGUI(this);
		searchFrame = new searchPluginsGUI();
		tagFrame = new tagGUI();
		
	}
	
	
	

}
