
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru02 {

    public static String replace(String str, char orj, char replace) {

        String yeniStr = "";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == orj) {
                yeniStr += replace;
            } else {
                yeniStr += str.charAt(i);
            }
        }

        return yeniStr;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Bir Cümle Giriniz:");
        String cumle = s.nextLine();
        System.out.print("Değiştirilmesi istenen karakter: ");
        char degistirilecek = s.nextLine().charAt(0);
        System.out.print("Yerine koyulacak karakter: ");
        char yerineGelen = s.nextLine().charAt(0);

        System.out.println(replace(cumle, degistirilecek, yerineGelen));
    }

}
