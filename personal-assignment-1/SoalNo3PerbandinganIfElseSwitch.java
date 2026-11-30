import java.util.Scanner;

public class PerbandinganIfElseSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jenis kendaraan: ");
        String kendaraan = input.nextLine().trim().toLowerCase();

        System.out.println();
        System.out.println("=== Contoh if-else ===");
        if (kendaraan.equals("motor")) {
            System.out.println("Jenis: Kendaraan roda dua");
        } else if (kendaraan.equals("mobil")) {
            System.out.println("Jenis: Kendaraan roda empat");
        } else {
            System.out.println("Jenis: Kendaraan lainnya");
        }

        System.out.println();
        System.out.println("=== Contoh switch-case ===");
        switch (kendaraan) {
            case "motor":
                System.out.println("Jenis: Kendaraan roda dua");
                break;
            case "mobil":
                System.out.println("Jenis: Kendaraan roda empat");
                break;
            default:
                System.out.println("Jenis: Kendaraan lainnya");
        }

        int tarif;
        switch (kendaraan) {
            case "motor":
                tarif = 2_000;
                break;
            case "mobil":
                tarif = 5_000;
                break;
            default:
                tarif = 10_000;
        }

        System.out.println();
        System.out.println("=== Tarif Parkir ===");
        System.out.println("Jenis kendaraan: " + kendaraan);
        System.out.println("Tarif parkir: Rp" + tarif);

        input.close();
    }
}
