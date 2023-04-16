//@author yunusemrecoskun

package polikinlikhastatakip;

public class ArrayMetodlari {

    public void Listele(String[] array) {
        for (String s : array) {
            System.out.println(s);
        }
    }

    public void Listele(String[][] array) {
        for (String[] array1 : array) {
            for (int k = 0; k < array1.length; k++) {
                System.out.println(array1[k]);
            }
        }
    }

    public void satirIciniBosalt(String[][] matris, int sira) {
        for (int i = 0; i < 5; i++) {

            matris[sira][i] = null;

        }
    }

    public String[] ElemanEkle(String[] array, String s) {
        int uzunluk = array.length;
        String[] yeniArray = new String[uzunluk + 1];

        for (int i = 0; i < array.length; i++) {
            yeniArray[i] = array[i];
        }

        yeniArray[yeniArray.length - 1] = s;
        array = yeniArray;
        return array;

    }

    public void ElemanSil(String[] array, int indis) {
        array[indis] = null;
    }

    public void ElemanDegistir(String[] array, int indis, String s) {
        array[indis] = s;
    }

    public void susluYazdir(String[] array) {
        int sira = 1;

        for (int i = 0; i < array.length; i++) {
            System.out.println(sira++ + ". " + array[i]);
        }
    }

    public boolean ElemanAra(String[] array, String s) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(s)) {
                return true;
            }
        }
        return false;
    }

    public int ElemanİndisBul(String[] array, String s) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(s)) {
                return i;
            }
        }
        System.out.println("Eleman bulunamadi.");
        return -1;
    }
}
