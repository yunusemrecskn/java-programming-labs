/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

/**
 *
 * @author acer
 */
public class soru01 {

    static boolean varMi(int[] dizi, int sayi) {
        boolean bulunduMu = true;

        for (int i = 0; i < dizi.length; i++) {
            if (sayi == dizi[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        int[] dizi = {1, 2, 3, 4, 5, 6};
        int sayi = 4;
        System.out.println(varMi(dizi, sayi));
    }

}
