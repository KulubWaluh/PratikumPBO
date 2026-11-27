package Pertemuan8;

public class Pangkat {
    int angka;
    int pangkat;

    Pangkat(int angka, int pangkat) {
        this.angka = angka;
        this.pangkat = pangkat;
    }

    int hitung() {
        int hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * angka;
        }
        return hasil;
    }

    void tampilData() {
        System.out.println("Hasil " + angka + " pangkat " + pangkat + " = " + hitung());
    }
}
