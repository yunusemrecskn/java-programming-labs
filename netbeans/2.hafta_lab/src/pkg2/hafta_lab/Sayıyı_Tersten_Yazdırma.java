/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg2.hafta_lab;

/**
 *
 * @author acer
 */
public class Sayıyı_Tersten_Yazdırma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int sayi = 547;

        int birler, onlar, yüzler;

        birler = sayi % 10;
        sayi /= 10;

        onlar = sayi % 10;
        sayi /= 10;

        yüzler = sayi;

        sayi = (birler * 100 + onlar * 10 + yüzler);
        System.out.println("Sayının Tersi: " + sayi);

    }

}
