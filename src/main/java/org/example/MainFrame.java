package org.example;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    JPanel mainPanel,openPanel,aboutPanel;
    CardLayout cardLayout;
    JMenuBar menuBar;
    JMenu fileMenu, helpMenu, subMenu;
    JMenuItem newItem, openItem, saveItem, exitItem, aboutItem, contactItem;

    //constructor
    MainFrame(){
        initializeComponents();
        setupLayout();

        setJMenuBar(menuBar);
        add(mainPanel);
        setSize(400,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    //method to initialize components
    public void initializeComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        menuBar = new JMenuBar();
        openPanel = new JPanel();
        aboutPanel = new JPanel();
        openPanel.add(new JLabel("Open Panel"));
        aboutPanel.add(new JLabel("About Panel"));
    }
    private void setupLayout() {
        mainPanel.add(openPanel, "openPanel");
        mainPanel.add(aboutPanel, "aboutPanel");
        cardLayout.show(mainPanel, "openPanel");
        setJMenuBar(menuBar);
        add(mainPanel);
    }
    public JMenu createFileMenu() {
        fileMenu = new JMenu("File");

        return fileMenu;
    }
    public JMenu createHelpMenu() {
        helpMenu = new JMenu("Help");


        return helpMenu;
    }
    public void itemForFileMenu() {
        newItem = new JMenuItem("New");
        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        exitItem = new JMenuItem("Exit");
    }
}
