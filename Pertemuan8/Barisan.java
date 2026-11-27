package Pertemuan8;

public class Barisan {

    // Konsep pass-by-reference menggunakan array
    void buatBarisan(int[] deret) {
        int angka = 6;
        for (int i = 0; i < deret.length; i++) {
            deret[i] = angka;
            angka = angka * 2;
        }
    }

    void tampilData(int[] deret) {
        System.out.print("{");
        for (int i = 0; i < deret.length; i++) {
            System.out.print(deret[i]);
            if (i < deret.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
