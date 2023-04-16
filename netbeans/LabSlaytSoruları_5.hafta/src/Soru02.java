
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);

        int rastgeleSayi = (int) (Math.random() * 101);
        System.out.println("Tahmin edilecek sayı : " + rastgeleSayi);

        System.out.println("Tahmininizi giriniz (1-100 arasında): ");
        int tahmin = s.nextInt();

        while (tahmin != rastgeleSayi) {    // doğru tahmin edilene kadar

            if (tahmin < rastgeleSayi) {
                System.out.println("Daha büyük bir tahminde bulun ! ");
            } else {
                System.out.println("Daha küçük bir tahminde bulun ! ");
            }

            tahmin = s.nextInt();
        }

        System.out.println("Tebrikler !!");
    }

}
