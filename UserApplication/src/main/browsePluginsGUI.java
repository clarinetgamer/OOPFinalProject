package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class browsePluginsGUI extends JFrame {
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JComboBox tagBox;
    private JLabel searchLabel;
    private JComboBox searchTypeBox;
    private JPanel panel;
    private JButton editButton;
    private JScrollPane scrollPane;
    private JLabel tagLabel;
    private JButton cancelButton;
    

    public browsePluginsGUI() {

        scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<>(listModel);
        scrollPane.setViewportView(pluginList);
        
        //overriding the display to render only the plugin name and tag 
        pluginList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setText("NAME: " +((AudioPlugin) value).getVisibleName() + ", TAG: " +((AudioPlugin) value).getTag());
                return c;
            }
        });

        panel = new JPanel();
        getContentPane().add(panel, BorderLayout.NORTH);
        searchLabel = new JLabel("search");
        panel.add(searchLabel);
        searchTypeBox = new JComboBox();
        panel.add(searchTypeBox);
        searchTypeBox.addItem("all");

        tagLabel = new JLabel("tag");
        panel.add(tagLabel);

        tagBox = new JComboBox();
        panel.add(tagBox);
        
        
        tagBox.addItem("all");
        
        
        
        editButton = new JButton("Edit Plugin");
        panel.add(editButton);
        
        cancelButton = new JButton("Cancel");
        panel.add(cancelButton);
        cancelButton.addActionListener(e->{
        	setVisible(false);
        });
        editButton.addActionListener(e -> editPlugin());
        //create the tags
        PluginManager.getDistinctTags().forEach(tag -> tagBox.addItem(tag));
        
        tagBox.addActionListener(e -> displayPlugins());
        
        searchTypeBox.addItem("Ableton Compatible");
        searchTypeBox.addItem("Logic Compatible");
        searchTypeBox.addItem("ProTools Compatible");
        searchTypeBox.addActionListener(e -> displayPlugins());
        

        //to initialize
        displayPlugins();

        setResizable(false);
		setBounds(200, 200, 1000, 500);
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
        String query = null;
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










