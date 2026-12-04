package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class browsePluginsGUI extends JFrame {

    private JTextField txtSearch;
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JComboBox tagBox;
    private JPanel panel;
    private JButton btnEdit;
    public static int counter=0;
    

    public browsePluginsGUI() {

        JScrollPane scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<>(listModel);
        scrollPane.setViewportView(pluginList);
        
        //overriding the display to render only the plugin name and tag 
        pluginList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setText(counter+"NAME: " +((AudioPlugin) value).getVisiblename() + ", TAG: " +((AudioPlugin) value).getTag());
                counter++;
                return c;
            }
        });

        panel = new JPanel();
        getContentPane().add(panel, BorderLayout.NORTH);
        
        JLabel lblSearch = new JLabel("search");
        panel.add(lblSearch);

        txtSearch = new JTextField();
        panel.add(txtSearch);
        txtSearch.setColumns(10);

        JLabel lblTag = new JLabel("tag");
        panel.add(lblTag);

        tagBox = new JComboBox();
        panel.add(tagBox);
        
        
        tagBox.addItem("all");
        
        btnEdit = new JButton("Edit Plugin");
        panel.add(btnEdit);
        btnEdit.addActionListener(e -> editPlugin());
        //create the tags
        PluginManager.getDistinctTags().forEach(tag -> tagBox.addItem(tag));
        
        tagBox.addActionListener(e -> displayPlugins());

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
        String query = txtSearch.getText().trim().toLowerCase();
        String selectedTag = (String) tagBox.getSelectedItem();

        //to prevent reloading everything on every typed letter
        listModel.clear();
        ArrayList<AudioPlugin> result = PluginManager.search(query, selectedTag);
        
        for (AudioPlugin p : result) {
        	listModel.addElement(p);
        }
    }

    
}







