class BangunRuang {
    public double volume() {
        return 0;
    }

    public double luasPermukaan() {
        return 0;
    }

    public void cetak() {
        System.out.println("Bangun Ruang");
    }
}

class Balok2 extends BangunRuang {
    private double panjang, lebar, tinggi;

    public Balok2(double panjang, double lebar, double tinggi) {
        this.panjang = panjang;
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    public double volume() {
        return panjang * lebar * tinggi;
    }

    public double luasPermukaan() {
        return 2 * (panjang * lebar + panjang * tinggi + lebar * tinggi);
    }

    public void cetak() {
        System.out.println("Balok");
    }
}

class Kubus2 extends BangunRuang {
    private double sisi;

    public Kubus2(double sisi) {
        this.sisi = sisi;
    }

    public double volume() {
        return sisi * sisi * sisi;
    }

    public double luasPermukaan() {
        return 6 * sisi * sisi;
    }

    public void cetak() {
        System.out.println("Kubus");
    }
}
