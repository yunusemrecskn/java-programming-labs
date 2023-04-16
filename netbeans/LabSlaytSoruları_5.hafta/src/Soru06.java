/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double sum = 0;
        int i = 3;
        int k = -1;
        for (double d = 1; d <= (2 * i - 1); d += 2) {
            k *= -1;
            sum += (k * (1 / d));

        }
        double pi = 4 * sum;

        System.out.println(pi);
    }

}
