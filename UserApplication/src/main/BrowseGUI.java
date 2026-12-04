package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class BrowseGUI extends JFrame {

    private JTextField searchField;
    private JList<String> pluginList;
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JComboBox tagBox;
    private JPanel panel;
    private JButton btnEdit;
    

    public BrowseGUI() {

        JScrollPane scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<>(listModel);
        scrollPane.setViewportView(pluginList);

        panel = new JPanel();
        getContentPane().add(panel, BorderLayout.NORTH);
        
        JLabel lblSearch = new JLabel("search");
        panel.add(lblSearch);

        searchField = new JTextField();
        panel.add(searchField);
        searchField.setColumns(10);

        JLabel lblTag = new JLabel("tag");
        panel.add(lblTag);

        tagBox = new JComboBox();
        panel.add(tagBox);
        
        
        tagBox.addItem("all");
        
        btnEdit = new JButton("Edit Plugin");
        panel.add(btnEdit);
        //create the tags
        PluginManager.getAllPlugins().stream().map(p -> p.getTag()).distinct().sorted().forEach(tag -> tagBox.addItem(tag));
        
        tagBox.addActionListener(e -> applyFilters());

        // Re-filter for every typed letter
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { 
            	applyFilters(); 
            }
            public void removeUpdate(DocumentEvent e) { 
            	applyFilters(); 
            }
            public void changedUpdate(DocumentEvent e) { 
            	applyFilters(); 
            }
        });
        

        //to initialize
        applyFilters();

        setSize(600, 400);
        setVisible(true);
    }

        
    
    private void applyFilters() {
        String query = searchField.getText().trim().toLowerCase();
        String selectedTag = (String) tagBox.getSelectedItem();

        //to prevent reloading everything on every typed letter
        listModel.clear();
        
        for (AudioPlugin p : PluginManager.getAllPlugins()) {
            if (matches(p, selectedTag, query)) {
                listModel.addElement(p.getVisiblename());
            }
        }
    }
    
    // right now applying both tag and search filter in one, but possibly better to divide up depending on implementation
    private boolean matches(AudioPlugin p, String selectedTag, String query) {
        boolean tagMatches = selectedTag == null || "all".equals(selectedTag) || selectedTag.equals(p.getTag());
        boolean searchMatches = query.isEmpty() || p.getVisiblename().toLowerCase().contains(query);
        return tagMatches && searchMatches;
    }
}







