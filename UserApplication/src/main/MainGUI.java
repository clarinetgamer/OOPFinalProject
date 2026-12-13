package main;
import javax.swing.*;
import java.awt.*;


public class MainGUI extends JFrame{
	private JPanel panel;
	
	private JButton browseBtn;
	private JButton searchBtn;
	private JButton tagBtn;
	private JButton quitBtn;

	
	private JLabel menuLbl;
	
	private JFrame browseFrame;
	private JFrame searchFrame;
	private JFrame tagFrame;

	private FileHandler FileHandler;
	private DatabaseHandler DatabaseHandler;
	
	private PluginManager PluginManager;

	public MainGUI(PluginManager PluginManager, FileHandler FileHandler, DatabaseHandler DatabaseHandler) {
		this.FileHandler = FileHandler;
		this.DatabaseHandler = DatabaseHandler;
		this.PluginManager = PluginManager;
		
		FileHandler.importStored();
		DatabaseHandler.readFromDatabaseJSON();
		FileHandler.checkDirectories();
		
		panel = new JPanel();
		panel.setLayout(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //triggers saving
		setBounds(200, 200, 970, 480);
		setTitle("Plugin Management Tool");
		setContentPane(panel);
		
		menuLbl = new JLabel("Main Menu", SwingConstants.CENTER);
		menuLbl.setBounds(385, 120, 200, 30);
        panel.add(menuLbl);
		
		browseBtn = new JButton("Browse Plugins");
		browseBtn.setBounds(385, 160, 200, 30);
		browseBtn.addActionListener(e->{
			clickBrowse();
		});
		panel.add(browseBtn);
		
		searchBtn = new JButton("Search Plugins");
		searchBtn.setBounds(385, 200, 200, 30);
		searchBtn.addActionListener(e->{
			clickSearch();
		});
		panel.add(searchBtn);
		
		
		tagBtn = new JButton("Tag Untagged Plugins");
		tagBtn.setBounds(385, 240, 200, 30);
		tagBtn.addActionListener(e-> {
			clickTag();
		});
		panel.add(tagBtn);
		
		quitBtn = new JButton("Quit");
		quitBtn.setBounds(385, 280, 200, 30);
		quitBtn.addActionListener(e-> {
			System.exit(ABORT);

		});
		panel.add(quitBtn);
		 
		browseFrame = new BrowsePluginsGUI(this, PluginManager);
		searchFrame = new SearchPluginsGUI(this, PluginManager);
		tagFrame = new TagGUI(this, PluginManager);
		show();
		
	}
	
	public void clickTag() {
		tagFrame.setBounds(getBounds());
		tagFrame.show();
		hide();
	}
	
	public void clickSearch() {
		searchFrame.setBounds(getBounds());
		searchFrame.show();
		hide();
	}
	
	public void clickBrowse() {
		browseFrame.setBounds(getBounds());
		browseFrame.show();
		hide();
	}
	
	
	

}
