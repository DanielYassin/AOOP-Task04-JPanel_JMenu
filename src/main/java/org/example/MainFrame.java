package org.example;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    JPanel mainPanel,openPanel,aboutPanel;
    CardLayout cardLayout;
    JMenuBar menuBar;

    //constructor
    MainFrame(){
        initializeComponents();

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
}
