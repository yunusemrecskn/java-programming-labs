/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

/**
 *
 * @author acer
 */
public class soru04 {

    public static void main(String[] args) {
        String[] metinler = {"araba", "uçak", "tır", "kamyon"};
        int boyutlar[] = new int[metinler.length];

        for (int i = 0; i < boyutlar.length; i++) {
            boyutlar[i] = metinler[i].length();
        }
        for (int i = 0; i < boyutlar.length; i++) {
            System.out.println(boyutlar[i]);

        }
    }

}
