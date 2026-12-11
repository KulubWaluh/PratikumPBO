package Pertemuan10;

public class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("Mobil | Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis);
    }
}
