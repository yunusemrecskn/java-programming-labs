package com.mycompany.vizeee;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.regex.Pattern;

public class EmailForm extends JFrame {

    private JTextField mailField, adField, soyadField;
    private JPasswordField şifreField;

    private JMenuBar menuBar;
    private JMenu menu;
    private JMenuItem newMenuItem, updateMenuItem, exitMenuItem;

    public EmailForm() {

        setTitle("Email Form");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        mailField = new JTextField(20);
        adField = new JTextField(20);
        soyadField = new JTextField(20);
        şifreField = new JPasswordField(20);

        newMenuItem = new JMenuItem("New");
        updateMenuItem = new JMenuItem("Update");
        exitMenuItem = new JMenuItem("Exit");

        newMenuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openNewForm();
            }
        });
        updateMenuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openUpdateForm();
            }
        });
        exitMenuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        menu = new JMenu("File");
        menu.add(newMenuItem);
        menu.add(updateMenuItem);
        menu.add(exitMenuItem);
        menuBar = new JMenuBar();
        menuBar.add(menu);

        setJMenuBar(menuBar);
        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(new JLabel("Email:"));
        panel.add(mailField);
        panel.add(new JLabel("Name:"));
        panel.add(adField);
        panel.add(new JLabel("Surname:"));
        panel.add(soyadField);
        panel.add(new JLabel("Password:"));
        panel.add(şifreField);
        add(panel, BorderLayout.CENTER);
    }

    private void openNewForm() {

        JTextField newMailField = new JTextField(20);
        JTextField newAdField = new JTextField(20);
        JTextField newSoyadField = new JTextField(20);
        JPasswordField newŞifreField = new JPasswordField(20);
        JButton saveButton = new JButton("Save");

        JFrame newFrame = new JFrame("New");
        newFrame.setSize(500, 300);
        newFrame.setLocationRelativeTo(null);
        newFrame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel newPanel = new JPanel(new GridLayout(5, 2));
        newPanel.add(new JLabel("Email:"));
        newPanel.add(newMailField);
        newPanel.add(new JLabel("Name:"));
 

    public class EmailForm implements ActionListener {

        private static final long serialVersionUID = 1L;

        private static final String DEFAULT_FILE_NAME = "kullanicilar.txt";
        private static final String DEFAULT_FILE_PATH = "";

        private JTextField mailField, adField, soyadField, şifreField;
        private JTextArea infoArea;

     
        private JMenuItem newMenuItem, updateMenuItem, exitMenuItem;

     
        private JFileChooser fileChooser;

        private final Pattern mailPattern = Pattern.compile("^\\w{3,}@(fsm)\\.edu\\.tr$");
        private final Pattern adPattern = Pattern.compile("^[A-Z][a-z]*$");
        private final Pattern soyadPattern = Pattern.compile("^[A-Z][a-z]*\\s?[A-Z]?[a-z]*$");
        private final Pattern şifrePattern = Pattern.compile("^.{10,}$");

        public EmailForm() {
            super("Kullanıcı Bilgileri Uygulaması");

            checkFile();

            createMenuBar();

            createForm();

            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            mainPanel.add(createFormPanel(), BorderLayout.NORTH);

            mainPanel.add(createInfoPanel(), BorderLayout.CENTER);

            add(mainPanel);

            setPreferredSize(new Dimension(600, 400));
            pack();
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);
        }

        private void checkFile() {
            File file = new File(DEFAULT_FILE_PATH + DEFAULT_FILE_NAME);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "Hata: Dosya oluşturulamadı");

        public EmailForm() {
            initUI();
            initData();
        }

        private void initUI() {
            mainFrame = new JFrame("mail");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            mainMenuBar = new JMenuBar();
            mainMenu = new JMenu("Menu");

            newMenuItem = new JMenuItem("New");
            newMenuItem.addActionListener(new NewMenuItemActionListener());
            mainMenu.add(newMenuItem);

            updateMenuItem = new JMenuItem("Update");
            updateMenuItem.addActionListener(new UpdateMenuItemActionListener());
            mainMenu.add(updateMenuItem);

            exitMenuItem = new JMenuItem("Exit");
            exitMenuItem.addActionListener(new ExitMenuItemActionListener());
            mainMenu.add(exitMenuItem);

            mainMenuBar.add(mainMenu);
            mainFrame.setJMenuBar(mainMenuBar);

            mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainFrame.getContentPane().add(mainPanel, BorderLayout.CENTER);

            dataTable = new JTable();
            dataTable.setModel(new DefaultTableModel(
                    new Object[][]{},
                    new String[]{"Mail", "Ad", "Soyad", "Şifre"}
            ));
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            for (int i = 0; i < dataTable.getColumnCount(); i++) {
                dataTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }
            dataTable.setFillsViewportHeight(true);
            dataTableScrollPane = new JScrollPane(dataTable);
            mainPanel.add(dataTable);

        private void Data() {
            DefaultTableModel model = (DefaultTableModel) dataTable.getModel();
            model.setRowCount(0);
            try (BufferedReader br = new BufferedReader(new FileReader(selectedFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split(",");
                    model.addRow(new Object[]{data[0], data[1], data[2], data[3], data[4]});
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Dosya Okunamadı Hatası");
                e.printStackTrace();
            }
        }

        private void showUpdateScreen() {
            String email = JOptionPane.showInputDialog(this, "Mail Adresinizi Girin:");
            if (mail != null && !mail.isEmpty()) {
                try (BufferedReader br = new BufferedReader(new FileReader(selectedFile))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] data = line.split(",");
                        if (data[0].equals(mail)) {
                            updateMailField.setText(data[0]);
                            updateAdField.setText(data[1]);
                            updateSoyadField.setText(data[2]);
                            updateŞifrefield.setText(data[3]);
                            updateRePasswordField.setText(data[3]);
                            updateScreen.setVisible(true);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(this, "Kullanıcı mail adresi " + mail + " bulunamadı");
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Dosya okuma hatası!");
                    e.printStackTrace();
                }
            }
        }

        private void performUpdate() {
            try {
                List<String> lines = Files.readAllLines(selectedFile.toPath());
                for (int i = 0; i < lines.size(); i++) {
                    String[] data = lines.get(i).split(",");
                    if (data[0].equals(updateMailField.getText())) {
                        String newData = String.join(",", new String[]{
                            updateMailField.getText(),
                            updateAdField.getText(),
                            updateSoyadField.getText(),
                            updateŞifrefield.getText(), "fsm.edu.tr"});
                        lines.set(i, newData);
                        Files.write(selectedFile.toPath(), lines);
                        loadTableData();
                        break;
                    }
                }
                JOptionPane.showMessageDialog(this, "Kullanıcı Başarıyla Güncellendi");
                updateScreen.setVisible(false);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Dosya Güncellemesi Yapılamadı");
                e.printStackTrace();
            }
        }

        newButton.addActionListener ( new ActionListener() {
   
        public void actionPerformed(ActionEvent e) {

            JFrame newFrame = new JFrame("Yeni Kullanıcı");
            newFrame.setSize(500, 400);
            newFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            saveButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    newFrame.dispose();
                    tabbedPane.setSelectedIndex(0);
                }
            });

            newFrame.setVisible(true);
        }
    }

    );

    updateButton.addActionListener ( new ActionListener() {
    

    public void actionPerformed(ActionEvent e) {
        if (foundUser == null) {
            JOptionPane.showMessageDialog(null, "Kullanıcı bulunamadı");
        } else {

            updateButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e)

                updateFrame.dispose();
                tabbedPane.setSelectedIndex (0);
            }
        }
        );

            updateFrame.setVisible(true);
        }
    }
}
);

exitButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        System.exit(0);
    }
});
tring mail = JOptionPane.showInputDialog("Mail adresi girin:");

        if (foundUser == null) {
            JOptionPane.showMessageDialog(null, "Kullanıcı bulunamadı");
        } else {

            updateButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e)

                updateFrame.dispose();
                tabbedPane.setSelectedIndex (0);
            }
        }
        );

            updateFrame.setVisible(true);
        }
    }
}
);

exitButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        System.exit(0);
    }
});