/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru03 {

    public static char randomCharacter(char a, char b) {
        return (char) (a + (Math.random() * (b - a)));
    }

    public static int randomNumber() {
        return (int) (Math.random() * 10 + 1);
    }

    public static void main(String[] args) {

        String password = "";
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                password += randomCharacter('A', 'Z');
            } else {
                password += randomNumber();
            }
        }

        System.out.println(password);

    }
}
