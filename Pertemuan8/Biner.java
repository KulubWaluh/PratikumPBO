package Pertemuan8;

public class Biner {
    int desimal;

    Biner(int desimal) {
        this.desimal = desimal;
    }

    String konversi() {
        if (desimal == 0) {
            return "0";
        }
        int temp = desimal;
        String hasil = "";
        while (temp > 0) {
            int sisa = temp % 2;
            hasil = sisa + hasil;
            temp = temp / 2;
        }
        return hasil;
    }

    void tampilData() {
        System.out.println("Biner dari " + desimal + " = " + konversi());
    }
}
