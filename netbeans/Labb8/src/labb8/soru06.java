/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labb8;

public class soru06 {

    public static void main(String[] args) {
        double[] maas = {200, 100, 1000, 4000, 5001};
        for (int i = 0; i < maas.length; i++) {
            if (maas[i] < 2000) {
                maas[i] += maas[i] / 10;
                System.out.println("Yeni maaşı: " + maas[i]);
            } else {
                System.out.println(maas[i]);
            }

        }
    }

}
