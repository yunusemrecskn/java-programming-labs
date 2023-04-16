/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Loops {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int counter = 10;
        // ekrana 0-100 arasında rastgele 10 tane sayı üreten programı yazınız..
        // bu sayılardan teklerin ve ciftlerin adedi ve her birinin ayrı ayrı toplamını 
        // ve her birinin aritmetik ortalamasını hesaplayınız...

        int numCount = 0, tekCounter = 0, ciftCounter = 0;
        int tekToplam = 0, ciftToplam = 0;
        int num = 0;
        while (counter > 0) {
            num = (int) (Math.random() * 10);
            if (!(num % 2 == 0)) {
                tekCounter++;
                tekToplam += num;
            } else {
                ciftCounter++;
                ciftToplam += num;
            }
            System.out.println("random numer " + ++numCount + " = " + num);
            counter--;
        }
        double ciftOrt = ((double) ciftToplam / ciftCounter);
        double tekOrt = (tekToplam / (double) tekCounter);
        System.out.println("tek sayıların adedi = " + tekCounter);
        System.out.println("tek sayıların toplamı = " + tekToplam);
        System.out.println("Cift sayıların adedi = " + ciftCounter);
        System.out.println("cift sayıların toplamı = " + ciftToplam);

        System.out.println("tek sayıların ortalaması = " + tekOrt);
        System.out.println("cift sayıların ortalaması = " + ciftOrt);

    }

}
