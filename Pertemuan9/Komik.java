package Pertemuan9;

public class Komik extends Produk {
    private int jumlahHalaman;
    private boolean hasHalaman;

    public Komik(String judul, String penulis) {
        super(judul, penulis);
        this.hasHalaman = false;
    }

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
        this.hasHalaman = true;
    }

    public void getInfoProduk() {
        if (hasHalaman) {
            System.out.println("Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumlahHalaman);
        } else {
            System.out.println("Komik | Judul: " + judul + ", Penulis: " + penulis);
        }
    }
}
