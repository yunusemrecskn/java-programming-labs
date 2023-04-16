package pkg5.haftajavaswing;

import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ListenerDemo extends JFrame {

    public ListenerDemo() throws HeadlessException {
        JButton buton1 = new JButton("Start");
        JButton buton2 = new JButton("Continue");
        JButton buton3 = new JButton("Continue");
        JButton buton4 = new JButton("Finish");

        JPanel panel = new JPanel();
        panel.add(buton1);
        panel.add(buton2);
        panel.add(buton3);
        panel.add(buton4);

        this.add(panel);

        buton1.addActionListener(new ActionListener(){
              public void actionPerformed(ActionEvent e){
                  System.out.println("sdada");
                          
              }
                  
              }
        }
 

    public static void main(String[] args) {
        JFrame demo = new ListenerDemo();
        demo.setTitle("Anonymous Listener Demo");
        demo.pack();
        demo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        demo.setVisible(true);
    }
}
