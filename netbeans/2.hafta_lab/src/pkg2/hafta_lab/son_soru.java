/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2.hafta_lab;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class son_soru {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);
        System.out.print("Vize Notunuzu Giriniz: ");
        int vnot = s.nextInt();

        System.out.print("Final Notunuzu Giriniz: ");
        int fnot = s.nextInt();

        double ort = ((vnot * 40) / 100) + ((fnot * 60) / 100);
        System.out.println("Dönem Sonu Notunuz: " + ort);

        if (ort <= 100 && ort > 75) {
            System.out.println("Harf Notunuz AA");

        } else if (ort >= 75 && ort < 40) {
            System.out.println("Hard Notunuz CC");
        } else {
            System.out.println("Harf Notunuz FF");
        }

    }

}
