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
public class Soru06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.print("Bir kelime giriniz : ");
        String kelime = sc.next();

        // küçük karakterleri büyükleriyle değiştireceğiz (karakter karakter kontrol ederek)
        String yeniKelime = "";
        int fark = 'A' - 'a';

        for (int i = 0; i < kelime.length(); i++) {
            yeniKelime += (char) (kelime.charAt(i) + fark);
        }

        System.out.println(yeniKelime);
    }

}
