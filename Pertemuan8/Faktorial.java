package Pertemuan8;

public class Faktorial {
    int n;

    Faktorial(int n) {
        this.n = n;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil = hasil * i;
        }
        return hasil;
    }

    void tampilData() {
        System.out.println("Nilai faktorial dari " + n + "! = " + hitung());
    }
}
