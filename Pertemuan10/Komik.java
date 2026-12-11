package Pertemuan10;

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

    @Override
    public String getInfoProduk() {
        if (hasHalaman) {
            return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumlahHalaman;
        }
        return "Komik | Judul: " + judul + ", Penulis: " + penulis;
    }
}
