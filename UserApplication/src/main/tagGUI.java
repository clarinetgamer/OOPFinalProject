package main;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;



public class tagGUI extends JFrame {
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JPanel panel;
    private JButton editButton;
    private JScrollPane scrollPane;
    private JLabel tagLabel;
    private JComboBox tag;
    private JButton cancelButton;
    

    public tagGUI() {

        scrollPane = new JScrollPane();
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        

        pluginList = new JList<>(listModel);
        pluginList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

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
        
        
        tagLabel = new JLabel("New Tag");
        panel.add(tagLabel);
        
  
        
        tag = new JComboBox(PluginManager.tagOptions);
		tag.setBounds(620, 31, 150, 30);
		panel.add(tag);
        
        editButton = new JButton("Set Tag");
        panel.add(editButton);
        
        cancelButton = new JButton("Cancel");
        panel.add(cancelButton);
        cancelButton.addActionListener(e->{
        	hide();
        });
        
        
        
        editButton.addActionListener(e -> tagPlugin());
        

        
        
        //to initialize
        displayPlugins();

        setResizable(false);
		setBounds(200, 200, 970, 480);
        setTitle("Tag Plugins");
    	hide();

    }
    
    private void tagPlugin() {
        AudioPlugin current = pluginList.getSelectedValue();
        if (current == null) {
            return;
        }
        current.setTag((String)tag.getSelectedItem());
        displayPlugins();
    }


    private void displayPlugins() {

        //to prevent reloading everything on every typed letter
        listModel.clear();
        ArrayList<AudioPlugin> result = PluginManager.getUntaggedPlugins();
        
        for (AudioPlugin p : result) {
        	listModel.addElement(p);
        }
    }

    
}







