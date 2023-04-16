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
public class Soru05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.print("Bir kelime giriniz : ");
        String kelime = sc.next();

        char istenmeyenKarakter;
        System.out.print("Değiştirilmek istenen karakteri giriniz : ");
        istenmeyenKarakter = sc.next().charAt(0);

        char yeniKarakter;
        System.out.print("Yerine koyulacak karakteri giriniz : ");
        yeniKarakter = sc.next().charAt(0);

        // istenmeyen karakteri değiştirerek kelimemizi burada oluşturacağız (karakter karakter kontrol ederek)
        String yeniKelime = "";

        for (int i = 0; i < kelime.length(); i++) {
            if (kelime.charAt(i) == istenmeyenKarakter) {   // değiştirme kontrolü
                yeniKelime += yeniKarakter;
            } else {
                yeniKelime += kelime.charAt(i);
            }
        }

        System.out.println(yeniKelime);
    }

}
