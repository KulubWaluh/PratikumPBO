package Pertemuan9;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOAL 1: MACAM-MACAM HEWAN (INHERITANCE) ===");
        KelompokHewan[] daftarHewan = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (KelompokHewan h : daftarHewan) {
            h.tampilJenis();
        }
        System.out.println("Contoh hewan:");
        for (KelompokHewan h : daftarHewan) {
            h.tampilContoh();
        }

        System.out.println("\n=== SOAL 2: LUAS SEGITIGA (PROTECTED) ===");
        Segitiga s = new Segitiga(10, 6);
        s.tampilLuas();

        System.out.println("\n=== SOAL 3: VOLUME KUBUS (PRIVATE & PUBLIC) ===");
        Kubus k = new Kubus(5);
        k.tampilVolume();

        System.out.println("\n=== SOAL 4: HEWAN & KUCING ===");
        Kucing kucing = new Kucing("Milo");
        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();

        System.out.println("\n=== SOAL 5: PRODUK, KOMIK & GAMES ===");
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto");
        Games game1 = new Games("Uncharted 4", "Neil Druckmann");
        komik1.getInfoProduk();
        game1.getInfoProduk();

        System.out.println("\n=== SOAL 6: KOMIK (HALAMAN) & GAMES (WAKTU MAIN) ===");
        Komik komik2 = new Komik(192, "One Piece", "Eiichiro Oda");
        Games game2 = new Games(40, "God of War", "Cory Barlog");
        komik2.getInfoProduk();
        game2.getInfoProduk();
    }
}
