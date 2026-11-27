package Pertemuan8;

public class Bidang {
    int panjang;
    int lebar;

    Bidang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int hitungLuas() {
        return panjang * lebar;
    }

    // Konsep objek sebagai parameter
    int hitungLuasHitam(Bidang dalam) {
        return this.hitungLuas() - dalam.hitungLuas();
    }
}
