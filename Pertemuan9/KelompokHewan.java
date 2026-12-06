package Pertemuan9;

public class KelompokHewan {
    protected String jenis;
    protected String contoh;

    public KelompokHewan(String jenis, String contoh) {
        this.jenis = jenis;
        this.contoh = contoh;
    }

    public void tampilJenis() {
        System.out.println("- " + jenis);
    }

    public void tampilContoh() {
        System.out.println("- " + jenis + ": " + contoh);
    }
}

class HewanBerkakiDua extends KelompokHewan {
    public HewanBerkakiDua() {
        super("hewan berkaki dua", "kangguru, ayam, bebek, dll");
    }
}

class HewanBerkakiEnam extends KelompokHewan {
    public HewanBerkakiEnam() {
        super("hewan berkaki enam", "capung, nyamuk, kupu-kupu, dll");
    }
}

class HewanBerkakiEmpat extends KelompokHewan {
    public HewanBerkakiEmpat() {
        super("hewan berkaki empat", "kucing, anjing, kuda, dll");
    }
}

class HewanBerkakiDelapan extends KelompokHewan {
    public HewanBerkakiDelapan() {
        super("hewan berkaki delapan", "kepiting, belalang, laba-laba, dll");
    }
}
