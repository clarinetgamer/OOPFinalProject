package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class searchPluginsGUI extends JFrame {

    private JTextField txtSearch;
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JComboBox tagBox;
    private JPanel panel;
    private JButton editBtn;
    private JLabel typeLabel;
    private JLabel tagLabel;
    private JLabel searchLabel;
    private JComboBox searchTypeBox;

    

    public searchPluginsGUI() {

        JScrollPane scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<>(listModel);
        scrollPane.setViewportView(pluginList);
        
        //overriding the display to render only the plugin name and tag 
        pluginList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setText("NAME: " +((AudioPlugin) value).getVisiblename() + ", TAG: " +((AudioPlugin) value).getTag());
           return c;
            }
        });

        panel = new JPanel();
        getContentPane().add(panel, BorderLayout.NORTH);
        
        searchLabel = new JLabel("search");
        panel.add(searchLabel);

        txtSearch = new JTextField();
        panel.add(txtSearch);
        txtSearch.setColumns(10);
        
        typeLabel = new JLabel("Type");
        panel.add(typeLabel);
        
        searchTypeBox = new JComboBox();
        panel.add(searchTypeBox);

        tagLabel = new JLabel("tag");
        panel.add(tagLabel);

        tagBox = new JComboBox();
        panel.add(tagBox);
        
        searchTypeBox.addItem("all");
        
        tagBox.addItem("all");
        
        editBtn = new JButton("Edit Plugin");
        panel.add(editBtn);
        editBtn.addActionListener(e -> editPlugin());
        //create the tags
        PluginManager.getDistinctTags().forEach(tag -> tagBox.addItem(tag));
        searchTypeBox.addItem("Logic/Ableton Compatible");
        //searchTypeBox.addItem("vst");
        searchTypeBox.addItem("ProTools Compatible");
        
        tagBox.addActionListener(e -> displayPlugins());
        searchTypeBox.addActionListener(e -> displayPlugins());
        // Re-filter for every typed letter
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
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

        setSize(600, 400);
        setVisible(true);
    }

    
    private void editPlugin() {
        AudioPlugin current = pluginList.getSelectedValue();
        if (current == null) {
            return;
        }
        new editPluginGUI(this, current).setVisible(true);
        refreshTags();
        
        //displayPlugins();
    }


    private void refreshTags() {
        String previous = (String) tagBox.getSelectedItem();

        tagBox.removeAllItems();
        tagBox.addItem("all");
        for (String tag : PluginManager.getDistinctTags()) {
            tagBox.addItem(tag);
    }
    }
    
    private void displayPlugins() {
    	ArrayList<AudioPlugin> result;
        String query = txtSearch.getText().trim().toLowerCase();
        String selectedTag = (String) tagBox.getSelectedItem();
        listModel.clear();
        if ("Logic/Ableton Compatible".equals(searchTypeBox.getSelectedItem()) ) {
        	result = PluginManager.searchAbletonLogic(query, selectedTag);
        }
        else if ("ProTools Compatible".equals(searchTypeBox.getSelectedItem()) ) {
        	result = PluginManager.searchProTools(query, selectedTag);
        }
        else {
        	result = PluginManager.search(query, selectedTag);
        }


       
		for (AudioPlugin p : result) {
        	listModel.addElement(p);
        }
    }

    
}







