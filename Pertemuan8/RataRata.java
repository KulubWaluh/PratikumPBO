package Pertemuan8;

public class RataRata {
    double[] nilai;
    double rata;

    // Nilai dikirim dari constructor
    RataRata(double[] nilai) {
        this.nilai = nilai;
    }

    RataRata() {
    }

    // Menggunakan konsep objek sebagai nilai kembali (return object)
    RataRata hitungRata() {
        double total = 0;
        for (int i = 0; i < nilai.length; i++) {
            total = total + nilai[i];
        }

        RataRata obj = new RataRata();
        obj.rata = total / nilai.length;
        return obj;
    }

    void tampilData() {
        System.out.println("Nilai Rata-rata: " + rata);
    }
}
