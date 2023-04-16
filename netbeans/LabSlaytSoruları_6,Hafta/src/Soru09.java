/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru09 {

    public static int hashKod(String metin, int b) {
        int hashKod = 0;
        for (int i = 0; i < metin.length(); i++) {
            hashKod += metin.charAt(i) * Math.pow(b, metin.length() - (i + 1));
        }
        return hashKod;
    }

    public static void main(String[] args) {
        System.out.println(hashKod("ABC", 31));
    }

}
