package Pertemuan9;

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

    public void getInfoProduk() {
        if (hasWaktuMain) {
            System.out.println("Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam");
        } else {
            System.out.println("Games | Judul: " + judul + ", Penulis: " + penulis);
        }
    }
}
