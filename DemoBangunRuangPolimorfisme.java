public class DemoBangunRuangPolimorfisme {
    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("Panjang balok: 10");
        System.out.println("Lebar balok: 5");
        System.out.println("Tinggi balok: 8");
        System.out.println("Sisi balok: 6");
        System.out.println();
        System.out.println("Sisi kubus: 6");
        System.out.println();

        BangunRuang br1 = new Balok2(10, 5, 8);
        BangunRuang br2 = new Kubus2(6);

        System.out.println("==============================");
        br1.cetak();
        System.out.println("Volume: " + br1.volume());
        System.out.println("Luas Permukaan: " + br1.luasPermukaan());

        System.out.println();

        br2.cetak();
        System.out.println("Volume: " + br2.volume());
        System.out.println("Luas Permukaan: " + br2.luasPermukaan());
    }
}
