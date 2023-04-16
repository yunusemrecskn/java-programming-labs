/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labsoruları;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class rakamlar_toplamı {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);
        System.out.println("Bir sayı giriniz: ");
        int sayi = s.nextInt();

        int toplam = 0;

        while (sayi > 0) {
            toplam += sayi % 10;
            sayi = sayi / 10;
        }
        System.out.println("Girilen sayının rakamları toplamı: " + toplam);
    }

}
