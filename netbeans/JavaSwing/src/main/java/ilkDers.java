
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class ilkDers {

    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setSize(200, 200);

        JPanel panel = new JPanel();
        frame.add(panel);
        JButton btn = new JButton("Buton");

        frame.getContentPane().add(btn);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }

}
