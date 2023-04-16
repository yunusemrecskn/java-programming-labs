/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class RandomSifre {

    static int randomNumber(int min, int max) {
        return (int) (min + Math.random() * (max - min + 1));
    }

    static char randomCharacter(char min, char max) {
        return (char) (min + Math.random() * (max - min + 1));
    }

    public static void main(String[] args) {
//        System.out.println(randomNumber(7, 150));
//        System.out.println(randomCharacter('A', 'Z'));
        String sifre = "";
        for (int i = 0; i < 10; i++) {

            if (i % 2 == 0) {
                sifre += randomCharacter('a', 'z');
            } else {
                sifre += randomNumber(1, 9);
            }
        }
        System.out.println("Oluşturulan şifre=" + sifre);
    }
}
