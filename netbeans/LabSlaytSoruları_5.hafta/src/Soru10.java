
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru10 {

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

        int orjinalSayi = temp;
        for (int i = 1; i <= basamakSayisi; i++) {
            int kalan = orjinalSayi % 10; // 7
            orjinalSayi = orjinalSayi / 10; // 19
            orjinalSayi = (kalan * (int) Math.pow(10, basamakSayisi - 1)) + orjinalSayi;

            boolean asalMi = true;
            for (int j = 2; j < orjinalSayi / 2; j++) {
                if (orjinalSayi % j == 0) {
                    asalMi = false;
                }
            }

            if (asalMi) {
                System.out.println(orjinalSayi + " asal");
            } else {
                System.out.println(orjinalSayi + " asal değil");
            }
        }

    }

}
