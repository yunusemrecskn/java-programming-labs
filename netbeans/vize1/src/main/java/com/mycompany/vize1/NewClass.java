/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vize1;

/**
 *
 * @author hp
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ExampleApplication extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // Form input fields
    private JTextField nameField;
    private JTextField surnameField;
    private JTextField emailField;
    private JPasswordField passwordField;

    // Buttons
    private JButton saveButton;
    private JButton updateButton;
    private JButton exitButton;

    // Menu
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenuItem newMenuItem;
    private JMenuItem updateMenuItem;
    private JMenuItem exitMenuItem;

    // Constructor
    public ExampleApplication() {

        // Set the title of the window
        setTitle("Example Application");

        // Set the layout of the window
        setLayout(new GridLayout(5, 2));

        // Create the form input fields
        nameField = new JTextField(20);
        surnameField = new JTextField(20);
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);

        // Create the buttons
        saveButton = new JButton("Kaydet");
        updateButton = new JButton("Güncelle");
        exitButton = new JButton("Çıkış");

        // Add action listeners to the buttons
        saveButton.addActionListener(this);
        updateButton.addActionListener(this);
        exitButton.addActionListener(this);

        // Create the menu bar
        menuBar = new JMenuBar();

        // Create the file menu
        fileMenu = new JMenu("Dosya");

        // Create the menu items
        newMenuItem = new JMenuItem("New");
        updateMenuItem = new JMenuItem("Update");
        exitMenuItem = new JMenuItem("Exit");

        // Add action listeners to the menu items
        newMenuItem.addActionListener(this);
        updateMenuItem.addActionListener(this);
        exitMenuItem.addActionListener(this);

        // Add the menu items to the file menu
        fileMenu.add(newMenuItem);
        fileMenu.add(updateMenuItem);
        fileMenu.add(exitMenuItem);

        // Add the file menu to the menu bar
        menuBar.add(fileMenu);

        // Set the menu bar of the window
        setJMenuBar(menuBar);

        // Add the components to the window
        add(new JLabel("Adı:"));
        add(nameField);
        add(new JLabel("Soyadı:"));
        add(surnameField);
        add(new JLabel("E-mail:"));
        add(emailField);
        add(new JLabel("Şifre:"));
        add(passwordField);
        add(saveButton);
        add(updateButton);

        // Set the size of the window and make it visible
        setSize(400, 250);
        setVisible(true);
    }

    // ActionListener method
    public void actionPerformed(ActionEvent e) {

        // Handle the "Kaydet" button
        if (e.getSource() == saveButton) {
            try {
                // Open a file chooser dialog to select a file to save the data
                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(this);

                if (result == JFileChooser.APPROVE_OPTION)
