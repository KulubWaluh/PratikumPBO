package Pertemuan10;

public class Games extends Produk {
    private int waktuMain;
    private boolean hasWaktuMain;

    public Games(String judul, String penulis) {
        super(judul, penulis);
        this.hasWaktuMain = false;
    }

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
        this.hasWaktuMain = true;
    }

    @Override
    public String getInfoProduk() {
        if (hasWaktuMain) {
            return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
        }
        return "Games | Judul: " + judul + ", Penulis: " + penulis;
    }
}
