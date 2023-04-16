package Antrenman_İçin;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class SwitchCaseSoru {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        char grade = 'K';

        switch (grade) {
            case 'A':
                System.out.println("AA İle Geçtiniz...");
                break;
            case 'B':
                System.out.println("BB İle Geçtiniz...");
                break;
            case 'C':
                System.out.println("CC İle Geçtiniz...");
                break;
            case 'D':
                System.out.println("DD İle Geçtiniz...");
                break;
            case 'F':
                System.out.println("Kaldınız...");
                break;
            default:
                System.out.println("Geçersiz Harf Girdiniz Tekrar Giriniz...");
                break;

        }

    }

}
