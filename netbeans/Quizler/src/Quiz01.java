
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);
        System.out.print("3 Basamaklı Bir Tam Sayı Giriniz: ");
        int sayi1 = s.nextInt();

        System.out.print("0 ve 9 Arasında Bir Tam Sayı Giriniz (0 ve 9 dahil) : ");
        int sayi2 = s.nextInt();

        System.out.print("0 ve 9 Arasında İkinci Tam Sayıyı Giriniz (0 ve 9 dahil): ");
        int sayi3 = s.nextInt();

        int sayac1 = 0;
        int sayac2 = 0;
        int temp = sayi1;

        int birler = sayi1 % 10;
        sayi1 /= 10;
        int onlar = sayi1 % 10;
        sayi1 /= 10;
        int yuzler = sayi1 % 10;

        if (sayi2 == birler) {
            sayac1++;
        }
        if (sayi2 == onlar) {
            sayac1++;
        }
        if (sayi2 == yuzler) {
            sayac1++;
        }
        if (sayi3 == birler) {
            sayac2++;
        }
        if (sayi3 == onlar) {
            sayac2++;
        }
        if (sayi3 == yuzler) {
            sayac2++;
        }

        System.out.println(temp + " sayısında " + sayi2 + " rakamı " + sayac1 + " defa " + sayi3 + " rakamı " + sayac2 + " defa geçer... ");

    }
}
