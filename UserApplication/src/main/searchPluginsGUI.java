package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class searchPluginsGUI extends JFrame {

    private JTextField searchText;
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JComboBox tagBox;
    private JPanel panel;
    private JButton editButton;
    private JLabel typeLabel;
    private JLabel tagLabel;
    private JLabel searchLabel;
    private JComboBox searchTypeBox;
    private JButton cancelButton;

    

    public searchPluginsGUI() {

        JScrollPane scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<>(listModel);
        pluginList.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        pluginList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        scrollPane.setViewportView(pluginList);
        

        panel = new JPanel();
        getContentPane().add(panel, BorderLayout.NORTH);
        
        searchLabel = new JLabel("Search");
        panel.add(searchLabel);

        searchText = new JTextField();
        panel.add(searchText);
        searchText.setColumns(10);
        
        typeLabel = new JLabel("Compatible With");
        panel.add(typeLabel);
        
        searchTypeBox = new JComboBox();
        panel.add(searchTypeBox);

        tagLabel = new JLabel("Tag");
        panel.add(tagLabel);

        tagBox = new JComboBox();
        panel.add(tagBox);
        
        searchTypeBox.addItem("Show All");
        
        tagBox.addItem("Show All");
        
        editButton = new JButton("Edit Plugin");
        panel.add(editButton);
        editButton.addActionListener(e -> editPlugin());
        
        cancelButton = new JButton("Cancel");
        panel.add(cancelButton);
        cancelButton.addActionListener(e->{
        	hide();
        });
        
        
        //create the tags
        for(String s: PluginManager.tagOptions) {
        	tagBox.addItem(s);
        }
        searchTypeBox.addItem("Ableton");
        searchTypeBox.addItem("Logic");
        searchTypeBox.addItem("ProTools");
        
        tagBox.addActionListener(e -> displayPlugins());
        searchTypeBox.addActionListener(e -> displayPlugins());
        // Re-filter for every typed letter
        searchText.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { 
            	displayPlugins(); 
            }
            public void removeUpdate(DocumentEvent e) { 
            	displayPlugins(); 
            }
            public void changedUpdate(DocumentEvent e) { 
            	displayPlugins(); 
            }
        });
        

        //to initialize
        displayPlugins();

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
        new editPluginGUI(this, current).setVisible(true);
    }

    
    private void displayPlugins() {
        String query = searchText.getText().trim().toLowerCase();
        String selectedTag = (String) tagBox.getSelectedItem();
        String searchType = (String) searchTypeBox.getSelectedItem();

        listModel.clear();

        for (AudioPlugin p : searchPlugin(query, selectedTag, searchType)) {
            listModel.addElement(p);
        }
    }

    private ArrayList<AudioPlugin> searchPlugin(String name, String tag, String searchType) {
        return PluginManager.search(name, tag, searchType);
    }

}







