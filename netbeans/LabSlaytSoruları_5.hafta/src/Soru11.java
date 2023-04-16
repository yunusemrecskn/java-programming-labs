
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru11 {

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

        for (int i = basamakSayisi; i > 0; i--) {
            // Checking number by successively removing 
            // leading ("left") digit. 
            /* n=3797, basamakSayisi=3 
            i=3 mod=1000 n%mod=797 
            i=2 mod=100 n%mod=97 
            i=3 mod=10 n%mod=7 */
            int mod = (int) Math.pow(10, i);

            boolean asalMi = true;
            for (int j = 2; j < temp % mod; j++) {
                if (temp % j == 0) {
                    asalMi = false;
                }
            }

            if (asalMi) {
                System.out.println(temp % mod + " asal");
            } else {
                System.out.println(temp % mod + " asal değil");
            }
        }
    }

}
