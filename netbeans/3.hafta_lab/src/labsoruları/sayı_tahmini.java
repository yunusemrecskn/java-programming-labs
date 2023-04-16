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
public class sayı_tahmini {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int cevap = 15;
        int tahmin = 0;

        if (tahmin != cevap) {
            Scanner s = new Scanner(System.in);
            System.out.println("Bir Tahmin Giriniz: ");
            int sayi = s.nextInt();

            if (sayi < cevap) {
                System.out.println("Daha büyük bir sayı giriniz...");
            } else if (sayi > cevap) {
                System.out.println("Daha küçük bir sayı giriniz...");
            } else {
                System.out.println("Cevap Doğru , Bravo...");
            }
        }
    }
}
