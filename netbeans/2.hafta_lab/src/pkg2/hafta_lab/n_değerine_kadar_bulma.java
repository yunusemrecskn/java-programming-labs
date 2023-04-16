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
public class n_değerine_kadar_bulma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);

        System.out.print("Bir N sayısı giriniz: ");
        int n = s.nextInt();
        
        int ort = ((n * (n + 1)) / 2);
        
        System.out.println("1'den n değerine kadar sayıların toplamı: " + ort);

    }

}
