public class Transaksi {
    private String namaProduk;
    private double harga;
    private int jumlah;

    private static double tarifPajak = 0.11;

    public Transaksi(String namaProduk, double harga, int jumlah) {
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public double hitungSubtotal() {
        return harga * jumlah;
    }

    public double hitungTotal() {
        double subtotal = hitungSubtotal();
        return subtotal + hitungPajak(subtotal);
    }

    public static double hitungPajak(double subtotal) {
        return subtotal * tarifPajak;
    }

    public static void main(String[] args) {
        Transaksi transaksi = new Transaksi("Printer", 2_500_000, 2);

        System.out.println("Produk: " + transaksi.namaProduk);
        System.out.println("Subtotal: Rp" + transaksi.hitungSubtotal());
        System.out.println("Pajak: Rp"
                + Transaksi.hitungPajak(transaksi.hitungSubtotal()));
        System.out.println("Total: Rp" + transaksi.hitungTotal());
    }
}
