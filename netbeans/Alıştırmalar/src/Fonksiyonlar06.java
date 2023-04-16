/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class Fonksiyonlar06 {

    public static void main(String[] args) {
        Car car1 = new Car();

        car1.color = "Gümüş";
        car1.model = "Ford";
        car1.engine = 1.3;
        car1.doors = 4;

        System.out.println("Araba Rengi:" + car1.color);
        System.out.println("Araba Modeli: " + car1.model);
        System.out.println("Araba Motor Hacmi: " + car1.engine);
        System.out.println("Araba Kapısı:" + car1.doors);
    }

}
