
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz0111 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner input = new Scanner(System.in);
        System.out.print("3 Basamaklı Bir Tam Sayı Giriniz: ");
        int ilkSayi = input.nextInt();

        int sayi = ilkSayi;

        System.out.print("0 Ve 9 Arasında Bir Rakam Giriniz (0-9 Dahil): ");
        int ilkRakam = input.nextInt();

        System.out.print("0 Ve 9 Arasında Bir Rakam Daha Giriniz (0-9 Dahil): ");
        int ikinciRakam = input.nextInt();

        int birler = sayi % 10;
        sayi = sayi / 10;
        int onlar = sayi % 10;
        sayi = sayi / 10;
        int yuzler = sayi % 10;

        int sonuc1 = 0;
        int sonuc2 = 0;

        if (ilkRakam == birler) {
            sonuc1++;
        }
        if (ilkRakam == onlar) {
            sonuc1++;
        }
        if (ilkRakam == yuzler) {
            sonuc1++;
        }

        if (ikinciRakam == birler) {
            sonuc2++;
        }
        if (ikinciRakam == onlar) {
            sonuc2++;
        }
        if (ikinciRakam == yuzler) {
            sonuc2++;
        }

        System.out.println(ilkSayi + " sayısında " + ilkRakam + " rakamı " + sonuc1 + " defa, " + ikinciRakam + " rakamı " + sonuc2 + " defa bulunur. ");
    }

}
