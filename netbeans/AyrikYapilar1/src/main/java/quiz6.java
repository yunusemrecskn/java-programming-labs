/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class quiz6 {

    public static void main(String[] args) {

        double toplam = 0.0;
        for (double n = 1.0; n <= 97.0; n += 2) {
            toplam += n / (n + 2);
        }
        System.out.println("1/3 + 3/5 + 5/7 + 7/9 + 9/11 + ..... + 95/97 + 97/99");

        System.out.println("Serinin Toplamı: " + toplam);
    }
}
