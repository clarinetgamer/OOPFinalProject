package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;


public class BrowseGUI extends JFrame {

    private JTextField searchField;
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JComboBox tagBox;
    private JPanel panel;
    

    public BrowseGUI() {

        JScrollPane scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<AudioPlugin>();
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
        
    }
}

