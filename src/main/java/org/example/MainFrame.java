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
        addMenuToMenuBar();
        actionListener();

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
    //method to set up layout
    private void setupLayout() {
        mainPanel.add(openPanel, "openPanel");
        mainPanel.add(aboutPanel, "aboutPanel");
        cardLayout.show(mainPanel, "openPanel");
        setJMenuBar(menuBar);
        add(mainPanel);
    }

    //method to create and config a file menu
    public JMenu createFileMenu() {
        fileMenu = new JMenu("File");

        itemForFileMenu();
        subMenu();

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveItem);
        fileMenu.add(subMenu);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        return fileMenu;
    }

    //method to create and config a help menu
    public JMenu createHelpMenu() {
        helpMenu = new JMenu("Help");

        itemForHelpMenu();

        helpMenu.add(aboutItem);
        helpMenu.add(contactItem);

        return helpMenu;
    }

    //method to create Item for file menu
    public void itemForFileMenu() {
        newItem = new JMenuItem("New");
        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        exitItem = new JMenuItem("Exit");
    }

    //method to create Item for help menu
    public void itemForHelpMenu() {
        aboutItem = new JMenuItem("About");
        contactItem = new JMenuItem("Contact");
    }

    //method to create sub menu
    public void subMenu() {
        subMenu = new JMenu("Save As");
        subMenu.add(new JMenuItem("Text File"));
        subMenu.add(new JMenuItem("PDF File"));
        subMenu.add(new JMenuItem("Word File"));
    }

    //method to add menu to menu bar
    public void addMenuToMenuBar() {
        menuBar.add(createFileMenu());
        menuBar.add(createHelpMenu());
    }

    //method to add action listener
    public void actionListener() {
        aboutItem.addActionListener((e) -> {
            cardLayout.show(mainPanel, "aboutPanel");
        });

        newItem.addActionListener((e) -> {
            cardLayout.show(mainPanel, "openPanel");
        });

    }
}
