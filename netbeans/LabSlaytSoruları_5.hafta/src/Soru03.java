
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner s = new Scanner(System.in);

        System.out.print("Bir tam sayı giriniz:");
        int sayi = s.nextInt();

        int temp = sayi;
        int basamakSayisi = 0;

        // Basamak Sayısı Hesapla
        while (sayi > 0) {
            sayi /= 10;
            basamakSayisi++;
        }

        sayi = temp;
        int armstronSayi = 0;
        while (sayi > 0) {
            int sonRakam = sayi % 10;
            armstronSayi += Math.pow(sonRakam, basamakSayisi);
            sayi /= 10;
        }

        if (armstronSayi == temp) {
            System.out.println("Armstrong Sayı");
        } else {
            System.out.println("Armstrong Sayı Değil");
        }
    }

}
