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
                setText("NAME: " +((AudioPlugin) value).getVisiblename() + ", TAG: " +((AudioPlugin) value).getTag());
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
        PluginManager.getAllPlugins().stream().map(p -> p.getTag()).distinct().sorted().forEach(tag -> tagBox.addItem(tag));
        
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
        displayPlugins();
    }

	private void displayPlugins() {
        String query = txtSearch.getText().trim().toLowerCase();
        String selectedTag = (String) tagBox.getSelectedItem();

        //to prevent reloading everything on every typed letter
        listModel.clear();
        
        for (AudioPlugin p : PluginManager.getAllPlugins()) {
            if (matches(p, selectedTag, query)) {
                listModel.addElement(p);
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







