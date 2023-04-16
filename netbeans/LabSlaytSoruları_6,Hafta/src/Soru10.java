
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru10 {

    public static String metniSil(String metin, String altMetin) {

        int len = metin.length();

        String yeniMetin = "";

        for (int d = 0; d < len; d++) {

            boolean eslestiMi = false;
            int wordLen = altMetin.length();

            for (int u = 0; u < wordLen; u++) {

                // skip characters until the characters are
                // not matching 
                if (metin.toLowerCase().charAt(d + u) == altMetin.toLowerCase().charAt(u)) {

                    if (u == wordLen - 1) {
                        eslestiMi = true;
                    }

                } else {
                    break;
                }
            }
            // if the current character is 
            // the start of matching characters
            // with `word`, skip `word.length()` characters
            if (eslestiMi) {
                d += wordLen;
            }

            if (d < len) {
                yeniMetin += metin.charAt(d);
            }

        }
        return yeniMetin;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bir metin giriniz:  ");
        String metin = sc.nextLine();

        System.out.print("Alt metin giriniz: ");
        String altMetin = sc.nextLine();
        System.out.println(metniSil(metin, altMetin));

    }

}
