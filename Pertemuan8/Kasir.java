package Pertemuan8;

public class Kasir {
    double harga;
    int jumlah;
    double diskon;

    // Overload 1: hanya harga barang
    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Overload 2: harga dan jumlah barang
    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Overload 3: data lengkap (harga, jumlah, diskon)
    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double subtotal = harga * jumlah;
        double potongan = subtotal * (diskon / 100);
        return subtotal - potongan;
    }

    void tampilData() {
        System.out.println("Harga Barang  : Rp " + (int) harga);
        System.out.println("Jumlah Barang : " + jumlah);
        System.out.println("Diskon        : " + (int) diskon + "%");
        System.out.println("Total Bayar   : Rp " + (int) hitungTotal());
    }
}
