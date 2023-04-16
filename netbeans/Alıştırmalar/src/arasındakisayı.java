
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class arasındakisayı {

    static void sayiYazdir(int sayi1, int sayi2) {
        for (int i = sayi1; i > sayi2; i--) {
            System.out.println(i + " ");

        }
    }

    public static void main(String[] args) {
        sayiYazdir(80, 12);
        sayiYazdir(12, 80);
    }

}
