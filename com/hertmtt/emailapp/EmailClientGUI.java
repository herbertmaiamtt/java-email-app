/*
    - Initialized the Main JFrame to create the primary window for our application with
      a size, and default close operation.
    - Set up a UI initialization method where all UI components will be initialized and
      added to the JFrame.
    - Ensured that our window will be visible to the user launching the application.
 */

package com.hertmtt.emailapp;

import javax.swing.*;
import java.awt.*;
import java.awt.BorderLayout.*;

public class EmailClientGUI extends JFrame{

    public EmailClientGUI() {
        setTitle("Java Email Client");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initUI();
        setVisible(true);
    }

    private void initUI() {
        // Initialization of UI components will be done here
        DefaultListModel<String> emailListModel = new DefaultListModel<>();
        JList<String> emailList = new JList<>(emailListModel);
        add(new JScrollPane(emailList), BorderLayout.WEST);

        JTextArea emailContent = new JTextArea();
        emailContent.setEditable(false);
        add(new JScrollPane(emailContent), BorderLayout.CENTER);

        JButton composeButton = new JButton("Compose");
        add(composeButton, BorderLayout.SOUTH);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new EmailClientGUI());
    }

}
