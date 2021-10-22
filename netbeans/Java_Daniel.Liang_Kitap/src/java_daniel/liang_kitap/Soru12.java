package java_daniel.liang_kitap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class Soru12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        int toplamSaniye = (1 * 60 * 60 + 40 * 60 + 35);
        double saattekiHiz = (24.0 / toplamSaniye) * 60 * 60;
        System.out.println("Kilometre Cinsinden Saatteki Hizi: " + saattekiHiz * 1.6);
    }

}
