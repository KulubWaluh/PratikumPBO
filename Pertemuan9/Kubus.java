package Pertemuan9;

public class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }

    public void tampilVolume() {
        System.out.println("Sisi Kubus   : " + getSisi());
        System.out.println("Volume Kubus = " + hitungVolume());
    }
}
