package labslaytsoruları_3.hafta;

import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru112 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);

        System.out.print("Vize Notu Giriniz:");
        double vizeNot = s.nextDouble();
        System.out.print("Final Notu Giriniz:");
        double finalNot = s.nextDouble();

        double donemSonu = (vizeNot * 0.4) + (finalNot * 0.6);

        if (donemSonu > 75) {
            System.out.println("AA");
        } else if (donemSonu > 40) {
            System.out.println("CC");
        } else {
            System.out.println("FF");
        }
    }

}
