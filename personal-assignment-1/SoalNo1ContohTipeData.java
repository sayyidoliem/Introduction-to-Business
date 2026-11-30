public class ContohTipeData {
    public static void main(String[] args) {
        // ini tipe data primitif
        int umur = 20;
        double nilaiAkhir = 87.5;
        char grade = 'A';
        boolean lulus = true;

        // tipe data non-primitif
        String nama = "Muslim";
        int[] daftarNilai = {80, 90, 85};
        Integer jumlahMataKuliah = 5;

        System.out.println("=== Data Mahasiwa ===");
        System.out.println("Umur: " + umur);
        System.out.println("Nilai akhir: " + nilaiAkhir);
        System.out.println("Grade: " + grade);
        System.out.println("Status lulus: " + lulus);
        System.out.println("Nama: " + nama);
        System.out.println("Nama dalam huruf kapital: "
                + nama.toUpperCase());
        System.out.println("Nilai petama: " + daftarNilai[0]);
        System.out.println("Jumlah mata kuliah: " + jumlahMataKuliah);
    }
}
