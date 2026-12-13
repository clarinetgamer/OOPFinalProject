package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class SearchPluginsGUI extends JFrame {

    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<AudioPlugin>();
    
    private JPanel panel;
	private JScrollPane scrollPane;
	
	private JLabel visNameLbl;
	private JLabel comLbl;
	private JLabel tagLbl;
    private JLabel tagSidebarLbl;
    private JLabel searchLbl;
    private JLabel compatibleLbl;
    
    private JComboBox tagBox;
    private JComboBox compatibleBox;
    
    private JButton editBtn;
    private JButton cancelBtn;
    
    private JTextField searchText;

    private PluginManager PluginManager;
	private JFrame parentFrame;

    public SearchPluginsGUI(JFrame parentFrame, PluginManager PluginManager) {
		this.PluginManager = PluginManager;
		this.parentFrame = parentFrame;

    	panel = new JPanel();
		panel.setLayout(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 970, 480);
		setTitle("Search Plugins");
		setContentPane(panel);
		
        pluginList = new JList<>(listModel);
		pluginList.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        pluginList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        scrollPane = new JScrollPane();
        scrollPane.setViewportView(pluginList);
		scrollPane.setBounds(50, 50, 720, 375);
		panel.add(scrollPane);
		
		visNameLbl = new JLabel("Name");
		visNameLbl.setBounds(50, 20, 265, 30);
		panel.add(visNameLbl);

		tagLbl = new JLabel("Tag");
		tagLbl.setBounds(350, 20, 265, 30);
		panel.add(tagLbl);

		comLbl = new JLabel("Comments");
		comLbl.setBounds(500, 20, 265, 30);
		panel.add(comLbl);
		
		compatibleLbl = new JLabel("Compatable With", SwingConstants.CENTER);
		compatibleLbl.setBounds(790, 50, 170, 30);
		panel.add(compatibleLbl);

		compatibleBox = new JComboBox();
		compatibleBox.addItem("Show All");
		compatibleBox.addItem("Ableton");
		compatibleBox.addItem("Logic");
		compatibleBox.addItem("ProTools");
		compatibleBox.setBounds(790, 75, 170, 30);
		panel.add(compatibleBox);

		tagSidebarLbl = new JLabel("Tag", SwingConstants.CENTER);
		tagSidebarLbl.setBounds(790, 100, 170, 30);
		panel.add(tagSidebarLbl);

		tagBox = new JComboBox();
		tagBox.addItem("Show All");
		for (String s : PluginManager.getTagOptions()) {
			tagBox.addItem(s);
		}
		tagBox.setBounds(790, 125, 170, 30);
		panel.add(tagBox);
		
        
        searchLbl = new JLabel("Search By Name:", SwingConstants.CENTER);
        searchLbl.setBounds(790, 150, 170, 30);
        panel.add(searchLbl);

        searchText = new JTextField();
        searchText.setBounds(790, 175, 170, 30);
        searchFieldsUpdate();
        panel.add(searchText);
        searchText.setColumns(10);
        
        editBtn = new JButton("Edit Plugin");
        editBtn.setBounds(790, 225, 170, 30);
        panel.add(editBtn);
        editBtn.addActionListener(e -> editPlugin());
        
		cancelBtn = new JButton("Back To Menu");
		cancelBtn.setBounds(790, 275, 170, 30);
		cancelBtn.addActionListener(e -> {
			parentFrame.setBounds(getBounds());
			parentFrame.show();
			tagBox.setSelectedIndex(0);
			compatibleBox.setSelectedIndex(0);
			searchText.setText("");
			hide();
			}); 
		panel.add(cancelBtn);
        

        //to initialize
        displayPlugins(PluginManager.search(searchText.getText().trim().toLowerCase(), (String) tagBox.getSelectedItem(), (String) compatibleBox.getSelectedItem()));

        setResizable(false);
		setBounds(200, 200, 970, 480);
        setTitle("Search Plugins");
    	hide();

    }

    
    private void editPlugin() {
        AudioPlugin current = pluginList.getSelectedValue();
        if (current == null) {
            return;
        }
        new EditPluginGUI(this, current, PluginManager).setVisible(true);
    }

    
    private void displayPlugins(ArrayList<AudioPlugin> results) {
   
        listModel.clear();

        for (AudioPlugin p : results) { 
            listModel.addElement(p);
        }
    }
    
    private void searchFieldsUpdate() {         // Re-filter for every typed letter
		tagBox.addActionListener(e -> displayPlugins(PluginManager.search(searchText.getText().trim().toLowerCase(), (String) tagBox.getSelectedItem(), (String) compatibleBox.getSelectedItem())));
		compatibleBox.addActionListener(e -> displayPlugins(PluginManager.search(searchText.getText().trim().toLowerCase(), (String) tagBox.getSelectedItem(), (String) compatibleBox.getSelectedItem())));
    	searchText.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { 
            	displayPlugins(PluginManager.search(searchText.getText().trim().toLowerCase(), (String) tagBox.getSelectedItem(), (String) compatibleBox.getSelectedItem())); 
            }
            public void removeUpdate(DocumentEvent e) { 
            	displayPlugins(PluginManager.search(searchText.getText().trim().toLowerCase(), (String) tagBox.getSelectedItem(), (String) compatibleBox.getSelectedItem())); 
            }
            public void changedUpdate(DocumentEvent e) { 
            	displayPlugins(PluginManager.search(searchText.getText().trim().toLowerCase(), (String) tagBox.getSelectedItem(), (String) compatibleBox.getSelectedItem())); 
            }
        });
    }


}







