
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz066 {

    public static String parcala(String metin, char karakter) {
        String yeniCumle = "";
        for (int i = 0; i < metin.length(); i++) {
            yeniCumle += metin.charAt(i);
            if (metin.charAt(i) == karakter) {
                yeniCumle += "";
                System.out.println();
            } else {
                System.out.print(yeniCumle);
            }
            yeniCumle = "";
        }
        return yeniCumle;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Bir cümle giriniz: ");
        String cumle = s.nextLine();
        System.out.print("Krakter giriniz: ");
        char karakter = s.next().charAt(0);
        System.out.println(parcala(cumle, karakter));

    }

}
