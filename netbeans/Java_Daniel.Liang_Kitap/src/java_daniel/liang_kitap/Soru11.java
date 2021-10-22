package java_daniel.liang_kitap;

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
        
        int yil = 365;
        double mevcutNufus = 312032486.0;
        int toplamSaat = yil * 24;
        int toplamSaniye = toplamSaat * 3600;
        double dogum = toplamSaniye / 7.0;
        double olum = toplamSaniye / 13.0;
        double goc = toplamSaniye / 45.0;
        //1.yıl
        double yeniNufus = (mevcutNufus + dogum + goc) - olum;
        System.out.println("1.Yıldaki Toplam Nüfus: " + " " + yeniNufus);
        //2.yıl
        double yeniNufus2 = (yeniNufus + dogum + goc) - olum;
        System.out.println("2.Yıldaki Toplam Nüfus: " + " " + yeniNufus2);
        //3.yıl
        double yeniNufus3 = (yeniNufus2 + dogum + goc) - olum;
        System.out.println("3.Yıldaki Toplam Nüfüs: " + " " + yeniNufus3);
        //4.yıl
        double yeniNufus4 = (yeniNufus3 + dogum + goc) - olum;
        System.out.println("4.Yıldaki Toplam Nüfus: " + " " + yeniNufus4);
        //5.yıl
        double yeniNufus5 = (yeniNufus4 + dogum + goc) - olum;
        System.out.println("5.Yıldaki Toplam Nüfus: " + " " + yeniNufus5);

    }

}
