/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6;

/**
 *
 * @author acer
 */
public class soru10 {

    static int aralik(int min, int max) {
        return (int) (min + Math.random() * (max - min + 1));
    }

    static char character(char min, char max) {
        return (char) (min + Math.random() * (max - min + 1));
    }

    public static void main(String[] args) {
        String sifre = "";

        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                sifre += aralik(1, 9);
            } else {
                sifre += character('a', 'z');
            }

        }
        System.out.println("Random Şifreniz: " + sifre);

    }

}
