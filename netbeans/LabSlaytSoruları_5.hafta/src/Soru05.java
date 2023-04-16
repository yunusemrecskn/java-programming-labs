/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double e = 1;
        int faktoriyel = 1;
        for (int i = 1; i < 5; i++) {
            faktoriyel *= i;
            e += (1.0 / faktoriyel);
        }

        System.out.println("e:" + e);

        e = 1;
        for (int i = 1; i < 5; i++) {
            faktoriyel = 1;
            for (int j = 1; j <= i; j++) {
                faktoriyel *= j;
            }
            e += (1.0 / faktoriyel);
        }
        System.out.println("e:" + e);
    }

}
