/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6;

/**
 *
 * @author acer
 */
public class soru05 {

    static boolean asalMi(int sayi) {
        if (sayi > 1) {
            for (int i = 2; i < sayi; i++) {
                if (sayi % i == 0) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(asalMi(5));

    }
}
