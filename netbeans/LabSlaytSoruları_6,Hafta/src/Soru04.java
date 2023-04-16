/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru04 {

    public static boolean gecerliParolaMi(String password) {

        int digitCount = 0;
        int capitalCount = 0;
        int specialCount = 0;

        for (int i = 0; i < password.length(); i++) {
            char ithChar = password.charAt(i);
            if (ithChar > 47 && ithChar < 58) {
                digitCount++;
            }
            if (ithChar > 64 && ithChar < 91) {
                capitalCount++;
            }
            if (ithChar == '!' || ithChar == '?' || ithChar == '_') {
                specialCount++;
            }
        }

        return password.length() > 6 && digitCount >= 2 && capitalCount >= 1 && specialCount >= 3;

    }

    public static void main(String[] args) {

        System.out.println(gecerliParolaMi("P4ss_w0rd!?"));
    }
}
