/**
 * @file Proje klasörü
 * @description Polikinlik Hasta Takip
 * @assignment 1
 * @date 05.06.2022
 * @author Yunus Emre Coşkun (yunusemre.coskun@stu.fsm.edu.tr) (2021221055)
 */
// Array eleman ekleme çalışmıyor.
package PolikinlikSistemi;

import java.util.Scanner;

public class testt {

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
        System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
        while (true) {

            String anaSecim = input.nextLine();
            if (anaSecim.equals("q")) {
                System.out.println("Hoşça kal!...");
                break;
            }
            if (anaSecim.equals("a")) {

                System.out.print("Ad ve Soyad Giriniz: ");
                String isim = input.nextLine();
                if (hasta.isimKontrol(isim)) {
                    System.out.println("İsim sayı içeremez.");
                    System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                            + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
                    continue;
                }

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
                if (klinikGiris > 5 && klinikGiris < 0) {
                    System.out.println("Geçersiz klinik");
                    System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                            + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
                } else {
                    String[] klinikIsmiArray = klinik.getKlinikler();
                    klinik.setKlinikİsim(klinikIsmiArray[klinikGiris - 1]);

                    System.out.println("Doktor seçiniz...");
                    ametodlari.susluYazdir(doktor.getDoktorlar());
                    int doktorGiris = input.nextInt();
                    if (doktorGiris > 4 && doktorGiris < 0) {
                        System.out.println("Geçersiz doktor");
                        System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                                + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
                    } else {
                        String[] doktorIsimArray = doktor.getDoktorlar();
                        doktor.setIsim(doktorIsimArray[doktorGiris - 1]);

                        System.out.println("Gün seçiniz: ");
                        tarih.mevcutTarihleriYazdir(07, 2022);
                        tarih.setGun(input.nextInt() + 22);
                        String tamTarih = tarih.getGun() + "/" + "06" + "/" + 2022;
                        tarih.setTamTarih(tamTarih);
                        System.out.println("Randevunuz oluşturuldu...\n----------------------");

                        hasta.hastaBilgileriDoldur(hastaBilgileri, hastaSayisi, hasta.getAd(),
                                hasta.getId(), klinik.getKlinikİsim(), doktor.getIsim(), tarih.getTamTarih());
                        System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                                + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");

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
                System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                        + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");

            }

            if (anaSecim.equals("c")) {
                System.out.println("a. Doktorlari düzenle \nb. Klinikleri düzenle");
                String yonetimSecimGiris = input.nextLine();
                if (yonetimSecimGiris.equals("a")) {
                    String[] doktorlar = doktor.getDoktorlar();
                    ametodlari.Listele(doktorlar);
                    System.out.print("Eklemek ya da çikarmak istediğiniz doktorun ismi: ");
                    String doktorIsim = input.nextLine();

                    if (ametodlari.ElemanAra(doktorlar, doktorIsim)) {
                        ametodlari.ElemanSil(doktorlar, ametodlari.ElemanIndisBul(doktorlar, doktorIsim));
                        System.out.println(doktorIsim + " doktorlardan silindi.");
                        continue;
                    } else {
                        System.out.println("Girdiğiniz isimde doktor bulunamadi.");
                        doktor.setDoktorlar(ametodlari.ElemanEkle(doktorlar, doktorIsim));
                        System.out.println(doktorIsim + " yeni doktor olarak eklendi.");
                        System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                                + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
                        continue;
                    }
                }

                if (yonetimSecimGiris.equals("b")) {
                    String[] klinikler = klinik.getKlinikler();
                    ametodlari.Listele(klinikler);
                    System.out.println("Eklemek ya da çikarmak istediğiniz klinik: ");
                    String klinikIsim = input.nextLine();
                    if (ametodlari.ElemanAra(klinikler, klinikIsim)) {
                        ametodlari.ElemanSil(klinikler, ametodlari.ElemanIndisBul(klinikler, klinikIsim));
                        System.out.println(klinikIsim + " kliniklerden silindi.");
                        System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                                + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
                        continue;
                    } else {
                        System.out.println("Girdiğiniz adda bir klinik bulunamadi.");
                        klinik.setKlinikler(ametodlari.ElemanEkle(klinikler, klinikIsim));
                        System.out.println(klinikIsim + " yeni klinik olarak eklendi.");
                        System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                                + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");
                        continue;
                    }
                }
                if (anaSecim.equals("b")) {

                    randevu.bilgileriGoster(hasta.getAd(), hasta.getId(), klinik, polikinlik, doktor);
                    System.out.println("Yapmak istediğiniz işlemi seçin (çikmak için 'q'): \n a. Hasta oluştur.\n "
                            + "b. Randevulari düzenle.\n c. Polikinlik düzenle (Yönetim) ");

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
