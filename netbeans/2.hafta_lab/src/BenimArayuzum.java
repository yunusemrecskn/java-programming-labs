
import java.awt.HeadlessException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author acer
 */
public class BenimArayuzum extends JFrame {
    
    public BenimArayuzum() throws HeadlessException {
        
        JButton buton = new JButton("Buton");
        JLabel label = new JLabel("Label");
        JTextField txt = new JTextField("TextField");
        
        JPanel panel = new JPanel();
        
        panel.add(txt);
        panel.add(label);
        panel.add(buton);
        this.add(panel);
        
    }
    
    public static void main(String[] args) {
        
        JFrame frame = new BenimArayuzum();
        frame.setSize(300, 300);
        frame.setTitle("Benim Arayüzüm");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        
    }
}
