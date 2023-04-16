/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class examplesumtoplam {

    public static void main(String[] args) {
        int sum = 0;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 3; j++) {
                sum += (2 * i + 3 * j);
            }
        }
        System.out.println("Cevap:" + sum);
    }

}
