
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz011 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner input = new Scanner(System.in);
        System.out.print("3 Basamaklı Bir Tam Sayı Giriniz: ");
        int x = input.nextInt();

        int birlerBasamagi = x % 10;
        x /= 10;
        int onlarBasamagi = x % 10;
        x /= 10;
        int yüzlerBasamagi = x % 10;
        x /= 10;

        System.out.print("Sayı İçinde Sorgulamak İstediğiniz İlk Rakam: ");
        int sayi1 = input.nextInt();

        System.out.print("Sayı İçinde Sorgulamak İstediğiniz İkinci Rakam: ");
        int sayi2 = input.nextInt();

        int sayac1 = 0;
        int sayac2 = 0;

        if (sayi1 == birlerBasamagi) {
            sayac1++;
        } else if (sayi1 == onlarBasamagi) {
            sayac1++;
        } else if (sayi1 == yüzlerBasamagi) {
            sayac1++;
        }

        if (sayi2 == birlerBasamagi) {
            sayac2++;
        } else if (sayi2 == onlarBasamagi) {
            sayac2++;
        } else if (sayi2 == yüzlerBasamagi) {
            sayac2++;
        }

        System.out.println(sayi1 + " den " + sayac1 + " tane var " + "ve " + sayi2 + " den " + sayac2 + " tane var... ");

    }

}
