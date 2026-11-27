package Pertemuan8;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOAL 1: FAKTORIAL ===");
        Faktorial f = new Faktorial(5);
        f.tampilData();

        System.out.println("\n=== SOAL 2: PANGKAT ===");
        Pangkat pkt = new Pangkat(2, 3);
        pkt.tampilData();

        System.out.println("\n=== SOAL 3: BINER ===");
        Biner b = new Biner(10);
        b.tampilData();

        System.out.println("\n=== SOAL 4: KASIR (OVERLOAD CONSTRUCTOR) ===");
        System.out.println("-- Kasir 1 (Hanya Harga): --");
        Kasir k1 = new Kasir(15000);
        k1.tampilData();

        System.out.println("\n-- Kasir 2 (Harga dan Jumlah): --");
        Kasir k2 = new Kasir(15000, 3);
        k2.tampilData();

        System.out.println("\n-- Kasir 3 (Harga, Jumlah, Diskon): --");
        Kasir k3 = new Kasir(15000, 3, 10);
        k3.tampilData();

        System.out.println("\n=== SOAL 5: LUAS BIDANG HITAM (OBJEK PARAMETER) ===");
        Bidang luar = new Bidang(10, 5);
        Bidang dalam = new Bidang(8, 4);
        System.out.println("Luas Bidang Luar  (10 x 5) = " + luar.hitungLuas());
        System.out.println("Luas Bidang Dalam (8 x 4)  = " + dalam.hitungLuas());
        int hasilLuas = luar.hitungLuasHitam(dalam);
        System.out.println("Luas Bidang Hitam          = " + hasilLuas);

        System.out.println("\n=== SOAL 6: RATA-RATA (OBJEK RETURN) ===");
        double[] nilai = {80, 85, 90, 75};
        RataRata data = new RataRata(nilai);
        RataRata hasilRata = data.hitungRata();
        hasilRata.tampilData();

        System.out.println("\n=== SOAL 7: BARISAN (PASS BY REFERENCE) ===");
        int[] deret = new int[5];
        Barisan baris = new Barisan();
        baris.buatBarisan(deret);
        System.out.print("Barisan Angka: ");
        baris.tampilData(deret);
    }
}
