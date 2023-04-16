/**
 * @file Proje klasörü
 * @description Polikinlik Hasta Takip
 * @assignment 1
 * @date 05.06.2022
 * @author Yunus Emre Coşkun (yunusemre.coskun@stu.fsm.edu.tr) (2021221055)
 *
 */

package polikinlikhastatakip;

import java.util.Scanner;

public class test {

    public static void main(String[] args) {

        ArrayMetodlari ametodlari = new ArrayMetodlari();

        int hastaSayisi = 0;

        Scanner input = new Scanner(System.in);
        Tarih tarih = new Tarih();
        Polikinlik polikinlik = new Polikinlik();
        Klinik klinik = new Klinik();
        Doktor doktor = new Doktor();
        Hasta hasta = new Hasta();
        Randevu randevu = new Randevu();

        System.out.println(polikinlik.getIsim() + " Randevu Sistemine Hoş Geldiniz...");

        while (true) {
            System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                    + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
            String anaSecim = input.nextLine();
            if (anaSecim.equals("q")) {
                System.out.println("Hoşça kal!...");
                break;
            }
            if (anaSecim.equals("a")) {

                System.out.print("Ad ve Soyad Giriniz: ");
                hasta.setAd(input.nextLine());

                System.out.print("TC Giriniz: ");
                hasta.setId(input.nextLine());

                System.out.println("Hasta oluşturuldu...");

                hastaSayisi++;
                String[][] hastaBilgileri = hasta.getHastaBilgileri();

                System.out.println("-----------------------");
                System.out.println("Klinik seciniz: ");
                ametodlari.susluYazdir(klinik.getKlinikler());
                int klinikGiris;
                try {
                    klinikGiris = input.nextInt();
                } catch (Exception e) {
                    System.out.println("Bir şeyler ters gitti :(");
                    break;
                }
                if (klinikGiris > 3 && klinikGiris < 0) {
                    System.out.println("Geçersiz klinik");
                } else {
                    String[] klinikİsmiArray = klinik.getKlinikler();
                    klinik.setKlinikİsim(klinikİsmiArray[klinikGiris - 1]);

                    System.out.println("Doktor seçiniz...");
                    ametodlari.susluYazdir(doktor.getDoktorlar());
                    int doktorGiris = input.nextInt();
                    if (doktorGiris > 3 && doktorGiris < 0) {
                        System.out.println("Geçersiz doktor");
                    } else {
                        String[] doktorİsimArray = doktor.getDoktorlar();
                        doktor.setIsim(doktorİsimArray[doktorGiris - 1]);

                        System.out.println("Gün seçiniz: ");
                        tarih.mevcutTarihleriYazdir(07, 2022);
                        tarih.setGun(input.nextInt() + 22);
                        String tamTarih = tarih.getGun() + "/" + "06" + "/" + 2022;
                        tarih.setTamTarih(tamTarih);
                        System.out.println("Randevunuz oluşturuldu...\n----------------------");
                        hasta.hastaBilgileriDoldur(hastaBilgileri, hastaSayisi, hasta.getAd(),
                                hasta.getId(), klinik.getKlinikİsim(), doktor.getIsim(), tarih.getTamTarih());

                    }
                }

            }
            if (anaSecim.equals("b")) {
                System.out.println("Hangi hastanin randevusunu silmek istiyorsunuz: ");
                hasta.hastalariYazdir(hasta.getHastaBilgileri());
                int hastaSilGiris = input.nextInt();
                System.out.println("Hasta başarıyla silindi.");

                String[][] hastalar = hasta.getHastaBilgileri();
                ametodlari.satirIciniBosalt(hastalar, hastaSilGiris);

            }

            if (anaSecim.equals("c")) {
                System.out.println("a. Doktorlari düzenle \nb. Klinikleri düzenle");
                String yonetimSecimGiris = input.nextLine();
                if (yonetimSecimGiris.equals("a")) {
                    String[] doktorlar = doktor.getDoktorlar();
                    ametodlari.Listele(doktorlar);
                    System.out.print("Eklemek ya da çikarmak istediğiniz doktorun ismi: ");
                    String doktorİsim = input.nextLine();

                    if (ametodlari.ElemanAra(doktorlar, doktorİsim)) {
                        ametodlari.ElemanSil(doktorlar, ametodlari.ElemanİndisBul(doktorlar, doktorİsim));
                        System.out.println(doktorİsim + " doktorlardan silindi.");
                        continue;
                    } else {
                        System.out.println("Girdiğiniz isimde doktor bulunamadi.");
                        ametodlari.ElemanEkle(doktorlar, doktorİsim);
                        System.out.println(doktorİsim + " yeni doktor olarak eklendi.");
                        continue;
                    }
                }

                if (yonetimSecimGiris.equals("b")) {
                    String[] klinikler = klinik.getKlinikler();
                    ametodlari.Listele(klinikler);
                    System.out.println("Eklemek ya da çikarmak istediğiniz klinik: ");
                    String klinikİsim = input.nextLine();
                    if (ametodlari.ElemanAra(klinikler, klinikİsim)) {
                        ametodlari.ElemanSil(klinikler, ametodlari.ElemanİndisBul(klinikler, klinikİsim));
                        System.out.println(klinikİsim + " kliniklerden silindi.");
                        continue;
                    } else {
                        System.out.println("Girdiğiniz adda bir klinik bulunamadi.");
                        ametodlari.ElemanEkle(klinikler, klinikİsim);
                        System.out.println(klinikİsim + " yeni klinik olarak eklendi.");
                        continue;
                    }
                }
                if (anaSecim.equals("b")) {

                    randevu.bilgileriGoster(hasta.getAd(), hasta.getId(), klinik, polikinlik, doktor);

                }
                if (anaSecim.equals("q")) {
                    System.out.println("Hoşça kal!...");
                    break;
                }
            }
        }
        input.close();
    }
}
