package main;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;



public class tagGUI extends JFrame {
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    private JPanel panel;
    private JButton editButton;
    private JScrollPane scrollPane;
    private JLabel tagLabel;
    private JTextField tagText;
    private JButton cancelButton;
    

    public tagGUI() {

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
        
        
        tagLabel = new JLabel("Untagged Plugins");
        panel.add(tagLabel);
        
  
        
        tagText = new JTextField("untagged");
        panel.add(tagText);
        tagText.setColumns(10);
        
        editButton = new JButton("Set Tag");
        panel.add(editButton);
        
        cancelButton = new JButton("Cancel");
        panel.add(cancelButton);
        cancelButton.addActionListener(e->{
        	setVisible(false);
        });
        
        
        
        editButton.addActionListener(e -> tagPlugin());
        

        
        
        //to initialize
        displayPlugins();

        setResizable(false);
		setBounds(200, 200, 1000, 500);
        setVisible(true);
    }
    
    private void tagPlugin() {
        AudioPlugin current = pluginList.getSelectedValue();
        if (current == null) {
            return;
        }
        current.setTag(tagText.getText());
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







