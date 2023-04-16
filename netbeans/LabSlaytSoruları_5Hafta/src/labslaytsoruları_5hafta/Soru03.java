package labslaytsoruları_5hafta;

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
        Scanner sc = new Scanner(System.in);

        String cevaplar;
        String cevapAnahtari;

        // kendi cevaplarımızda boş olabilir diye nextLine() metoduyla okuduk
        System.out.print("Kendi cevaplarınızı giriniz : ");
        cevaplar = sc.nextLine();

        System.out.print("Cevap anahtarını giriniz : ");
        cevapAnahtari = sc.next();

        int dogruSayisi = 0;
        for (int i = 0; i < cevaplar.length(); i++) {
            if (cevaplar.charAt(i) == cevapAnahtari.charAt(i)) {
                dogruSayisi++;
            }
        }

        System.out.println("Doğru sayısı : " + dogruSayisi);
    }

}
