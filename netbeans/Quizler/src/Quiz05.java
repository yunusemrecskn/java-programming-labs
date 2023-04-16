
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("9 haneli bir sayı giriniz: ");
        String text = input.nextLine();
        int num = 0;
        int total = 0;
        int a = 10;

        if (text.length() < 9) {
            System.out.println("Girdi uygun formatta değil");
        } else {
            for (int i = 0; i < text.length(); i++) {
                num = Integer.parseInt(text.charAt(i) + "");
                total += num * a;
                a--;

            }

            System.out.println("Toplam=" + total);
            if (total % 11 == 0) {
                System.out.println("Girilen sayı geçerlidir.");
            } else {
                System.out.println("Girilen sayı geçersizdir.");
            }

        }
    }
}
