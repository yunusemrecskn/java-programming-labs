/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author acer
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        T t1 = new T();
        T t2 = new T();
        System.out.println("t1 = " + t1.i + "j = " + t1.j);
        System.out.println("t2 = " + t2.i + "j = " + t2.j);
    }
}

class T {

    static int i = 0;
    int j = 0;

    T() {
        i++;
        j = 1;
    }
}
