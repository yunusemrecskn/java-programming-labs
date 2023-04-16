
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class soru03 {

    static double ortalama(double ortalma) {
        Scanner s = new Scanner(System.in);
        System.out.println("Dizi Boyutu Giriniz: ");
        int sayi = s.nextInt();
        int dizi[] = new int[sayi];
        int toplam = 0;
        for (int i = 0; i < sayi; i++) {
            System.out.println("Sayı Giriniz: ");
            dizi[i] = s.nextInt();
            toplam += dizi[i];

        }
        ortalma = (double) toplam * 1 / sayi;
        return ortalma;
    }

    public static void main(String[] args) {
        System.out.println(ortalama(0));
    }

}
