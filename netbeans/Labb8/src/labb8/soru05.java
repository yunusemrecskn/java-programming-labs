/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

import java.util.Scanner;

public class soru05 {

    public static void main(String[] args) {
        String[] gunler = {"Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar"};
        Scanner s = new Scanner(System.in);
        System.out.print("1 İle 7 Arasında Bir Sayı Giriniz: ");
        int sayi = s.nextInt();
        System.out.println("Kullanıcının Seçtiği Gün: " + gunler[sayi-1]);
    }

}
