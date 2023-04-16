/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Sayı_Bulma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int[] sayilar = new int[]{1, 2, 5, 7, 9, 0};
        int aranacak_Sayi = 5;
        boolean varMi = false;

        for (int sayi : sayilar) {
            if (sayi == aranacak_Sayi) {
                varMi = true;
                break;
            }
        }
        if (varMi) {
            System.out.println("Sayı Mevcuttur...");
        } else {
            System.out.println("Sayı Mevcut Değildir...");
        }
    }

}
