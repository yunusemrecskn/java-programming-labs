
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);
        System.out.print("Bir tam sayı giriniz:");
        int sayi = s.nextInt();
        int temp = sayi;

        int tersSayi = 0;
        while (sayi > 0) {
            tersSayi = (tersSayi * 10) + (sayi % 10);
            sayi /= 10;
        }

        int toplam = tersSayi + temp;

        temp = toplam;
        tersSayi = 0;
        while (toplam > 0) {
            tersSayi = (tersSayi * 10) + (toplam % 10);
            toplam /= 10;
        }

        if (tersSayi == temp) {
            System.out.println(temp + " Palindrome Sayı");
        } else {
            System.out.println(temp + " Palindrome Sayı Değil");
        }
    }
}
