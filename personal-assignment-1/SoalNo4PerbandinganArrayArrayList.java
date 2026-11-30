import java.util.ArrayList;

public class PerbandinganArrayArrayList {
    public static void main(String[] args) {
        String[] produkTetap = {"Laptop", "Printer", "Mouse"};

        System.out.println("=== Array ===");
        System.out.println("Jumlah produk: " + produkTetap.length);
        System.out.println("Produk pertama: " + produkTetap[0]);

        ArrayList<String> produk = new ArrayList<>();
        produk.add("Laptop");
        produk.add("Printer");
        produk.add("Mouse");
        produk.add("Keyboard");

        System.out.println();
        System.out.println("=== ArrayList ===");
        System.out.println("Data awal: " + produk);

        produk.add(1, "Monitor");
        System.out.println("Setelah Monitor ditambahkan: " + produk);

        boolean berhasilDihapus = produk.remove("Printer");
        if (berhasilDihapus) {
            System.out.println("Printer berhasil dihapus.");
        } else {
            System.out.println("Printer tidak ditemukan.");
        }

        String produkDihapus = produk.remove(0);
        System.out.println(produkDihapus + " dihapus dari daftar.");
        System.out.println("Data akhir: " + produk);
        System.out.println("Jumlah produk: " + produk.size());

        ArrayList<Integer> nomor = new ArrayList<>();
        nomor.add(10);
        nomor.add(20);
        nomor.add(30);
        nomor.remove(Integer.valueOf(20));
        System.out.println();
        System.out.println("ArrayList<Integer> setelah menghapus nilai 20: "
                + nomor);
    }
}
