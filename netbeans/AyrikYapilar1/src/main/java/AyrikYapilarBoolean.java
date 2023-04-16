
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author acer
 */
public class AyrikYapilarBoolean {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int weight = s.nextInt();
        System.out.println("Weight");

        int height = s.nextInt();
        System.out.println("Height");

        int age = s.nextInt();
        System.out.println("Age");

        if (age > 13 && age < 18) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }

        boolean first = (age > 13 && age < 18) ? true : false;
        System.out.println("1." + first);

        boolean second = (weight > 50 || height < 60) ? true : false;
        System.out.println("2." + second);

        boolean third = (weight > 50 && height < 60) ? true : false;
        System.out.println("3." + third);

        boolean forth = (weight > 50 ^ height < 60) ? true : false;
        System.out.println("4." + forth);

    }

}
