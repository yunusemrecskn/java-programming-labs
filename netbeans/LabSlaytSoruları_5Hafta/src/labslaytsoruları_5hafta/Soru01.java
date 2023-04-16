/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labslaytsoruları_5hafta;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class Soru01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //öglid teoremini bulma
        Scanner s = new Scanner(System.in);

        System.out.print("x1 Koordinatını Giriniz: ");
        int x1 = s.nextInt();
        System.out.print("x2 Koordinatını Giriniz: ");
        int y1 = s.nextInt();
        System.out.print("y1 Koordinatını Giriniz: ");
        int x2 = s.nextInt();
        System.out.print("y2 Koordinatını Giriniz: ");
        int y2 = s.nextInt();

        double teorem = Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((y1 - y2), 2));
        System.out.println("Sonç: " + teorem);

    }

}
