/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author acer
 */
public class Sayı_Asal_Mı {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int sayi = 25;
        int kalan = sayi % 2;
        //System.out.println(kalan);
        boolean asalMi = true;

        if (sayi == 1) {
            System.out.println("Sayı Asal Değildir..."); //çünkü en küçük asal sayı 1 dir...
            return;
        }

        if (sayi < 1) {
            System.out.println("Girilen Sayı Geçersizdir..."); 
        }

        for (int i = 2; i < sayi; i++) {
            if (sayi % i == 0) {
                asalMi = false;
            }
        }
        if (asalMi) {
            System.out.println("Sayı Asaldır...");
        } else {
            System.out.println("Sayı Asal Değildir...");
        }

    }

}
