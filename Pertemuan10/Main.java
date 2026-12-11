package Pertemuan10;

public class Main {
    public Main() {
        System.out.println("=== SOAL 1: POLIMORFISME BENTUK ===");
        Bentuk[] daftarBentuk = {
            new PersegiPanjang(10, 5),
            new BujurSangkar(4),
            new Segitiga(6, 8),
            new Lingkaran(7)
        };
        String[] namaBentuk = {
            "Persegi Panjang (10 x 5)",
            "Bujur Sangkar (sisi 4)",
            "Segitiga (alas 6, tinggi 8)",
            "Lingkaran (r = 7)"
        };
        for (int i = 0; i < daftarBentuk.length; i++) {
            System.out.printf("%s -> Luas: %.2f%n", namaBentuk[i], daftarBentuk[i].luas());
        }

        System.out.println("\n=== SOAL 2: INTERFACE DATA UNIVERSITAS ===");
        DataUniversitas univ = new UniversitasSuryakancana();
        univ.tampilData();

        System.out.println("\n=== SOAL 3-6: ABSTRACT PRODUK (PROTECTED, GETTER/SETTER, OVERRIDE) ===");
        Komik komik = new Komik(192, "One Piece", "Eiichiro Oda");
        Games game = new Games(40, "God of War", "Cory Barlog");
        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());

        komik.setJudul("One Piece Vol. 100");
        komik.setPenulis("Eiichiro Oda (Updated)");
        System.out.println("Setelah setter -> Judul: " + komik.getJudul() + ", Penulis: " + komik.getPenulis());
        System.out.println(komik.getInfoProduk());

        System.out.println("\n=== SOAL 7: KENDARAAN ===");
        Kendaraan[] daftarKendaraan = {
            new Mobil("MPV", "Avanza", "Darat"),
            new Pesawat("Komersial", "Boeing 737", "Udara"),
            new KapalLaut("Feri", "KM Kelud", "Laut")
        };
        for (Kendaraan k : daftarKendaraan) {
            k.informasi();
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
