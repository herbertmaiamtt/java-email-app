import javax.swing.*;
import javax.awt.BorderLayout.*;

package com.hertmtt.emailapp;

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
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new EmailClientGUI());
    }

}
