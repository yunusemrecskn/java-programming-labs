/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Fonksiyonlar05 {

    public static void skorHesapla(String name, int score) {
        System.out.println(name + " İsimli Oyuncunun Puanı: " + score);
    }

    public static void skorHesapla(int score) {
        System.out.println("İsimsiz Oyuncunun Puanı: " + score);
    }

    public static void skorHesapla(String name) {
        System.out.println(name + "İsimli Oyuncunun Puanı: " + 5000);
    }

    public static void main(String[] args) {
        skorHesapla("Yunus Emre", 3000);
        skorHesapla(1000);
        skorHesapla("Yunus Emre");
    }

}
