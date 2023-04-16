/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Mükemmel_Sayılar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //6 --> 1,2,3
        //28 --> 1,2,4,7,14

        int sayi = 5;
        int sonuc = 0;

        for (int i = 1; i < sayi; i++) {
            if (sayi % i == 0) {
                sonuc = sonuc + i;
            }
        }
        if (sonuc == sayi) {
            System.out.println("Mükemmel Sayıdır...");
        } else {
            System.out.println("Mükemmel Sayı Değildir...");
        }
    }

}
