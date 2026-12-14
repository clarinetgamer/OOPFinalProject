package main;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;



public class TagGUI extends JFrame {
    private JList<AudioPlugin> pluginList;
    private DefaultListModel<AudioPlugin> listModel = new DefaultListModel<>();
    
    private JPanel panel;
    private JScrollPane scrollPane;
    
	private JLabel visNameLbl;
	private JLabel comLbl;
	private JLabel tagLbl;
    private JLabel modTagLbl;
    
    private JComboBox tagBox;
    
    private JButton editBtn;
    private JButton cancelBtn;
    
    private PluginManager PluginManager;
	private JFrame parentFrame;
    

    public TagGUI(JFrame parentFrame, PluginManager PluginManager) {
		this.PluginManager = PluginManager;
		this.parentFrame = parentFrame;
    	
		panel = new JPanel();
		panel.setLayout(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(200, 200, 970, 480);
		setTitle("Tag Plugins");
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
        
        modTagLbl = new JLabel("New Tag:", SwingConstants.CENTER);
        modTagLbl.setBounds(790, 50, 170, 30);
        panel.add(modTagLbl);
        
        tagBox = new JComboBox(PluginManager.getTagOptions());
        tagBox.setBounds(790, 75, 170, 30);
		panel.add(tagBox);
        
        editBtn = new JButton("Set Tag");
        editBtn.setBounds(790, 125, 170, 30);
        editBtn.addActionListener(e -> {
        	tagPlugin(pluginList.getSelectedValue());
        	});
        panel.add(editBtn);
        
        cancelBtn = new JButton("Back To Menu");
		cancelBtn.setBounds(790, 175, 170, 30);
		cancelBtn.addActionListener(e -> {
			parentFrame.setBounds(getBounds());
			parentFrame.show();
			tagBox.setSelectedIndex(0);
			hide();
			}); 
		panel.add(cancelBtn);
		
		this.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentShown(ComponentEvent e) {
		        displayPlugins(PluginManager.getUntaggedPlugins());
			}
			
		});
       
        //to initialize
        displayPlugins(PluginManager.getUntaggedPlugins());
    	hide();

    }
    
    private void tagPlugin(AudioPlugin current) {
        if (current == null) {
            return;
        }
        current.setTag((String)tagBox.getSelectedItem());
        tagBox.setSelectedIndex(0);
        displayPlugins(PluginManager.getUntaggedPlugins());
    }


    private void displayPlugins(ArrayList<AudioPlugin> result) {

        //to prevent reloading everything on every typed letter
        listModel.clear();
        
        for (AudioPlugin p : result) {
        	listModel.addElement(p);
        }
    }

    
}







