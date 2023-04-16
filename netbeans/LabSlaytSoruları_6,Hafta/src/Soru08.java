/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Soru08 {

    public static int euclidean(int m, int n) {
        int r = 0;
        while (n != 0) {
            r = m % n;
            m = n;
            n = r;
        }

        return m;
    }

    public static void main(String[] args) {
        System.out.println(euclidean(60, 24));
    }

}
