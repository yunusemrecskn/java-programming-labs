
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Quiz06666 {

    public static String parcala(String metin, char karakter) {
        String Str = "";

        for (int i = 0; i < metin.length(); i++) {
            if (metin.charAt(i) == karakter) {
                Str += "\n";
            } else {
                Str += metin.charAt(i);
            }
        }

        return Str;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Bir cümle giriniz :");
        String cumle = s.nextLine();
        System.out.print("Bir char giriniz :");
        char ch = s.nextLine().charAt(0);

        System.out.println("Sonuç :\n" + parcala(cumle, ch));
    }

}
