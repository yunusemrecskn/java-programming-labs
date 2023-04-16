/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab9;

/**
 *
 * @author acer
 */
public class test {

    public static void main(String[] args) {
        Personel kisi = new Personel("Yunus", "Coşkun", 20);
        kisi.setMaas(5000);
        System.out.println(kisi.ad + " " + kisi.soyad + " " + kisi.calismaYil + " " + kisi.getMaas());

    }

}
