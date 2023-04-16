/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru06 {

    public static String format(int number, int width) {
        int number_len = String.valueOf(number).length();

        String newStr = "";
        for (int i = number_len; i < width; i++) {
            newStr += "0";
        }

        return newStr + number;
    }

    public static void main(String[] args) {
        System.out.println(format(39, 1));
    }

}
