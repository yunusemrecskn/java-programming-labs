/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

import java.util.Scanner;


public class soru02 {

    public static String replace(String str, char orj, char replace) {
        String yeni = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == orj) {
                yeni += replace;
            } else {
                yeni += str.charAt(i);
            }
        }
        return yeni;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Bir Kelime Giriniz: ");
        String str = s.nextLine();
        System.out.println("Değiştirilecek harf: ");
        char orj = s.next().charAt(0);
        System.out.println("Yerine Gelecek Yeni Harf: ");
        char replace = s.next().charAt(0);
        System.out.println(replace(str, orj, replace));

    }

}
