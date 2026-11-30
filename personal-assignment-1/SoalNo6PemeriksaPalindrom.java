import java.util.InputMismatchException;
import java.util.Scanner;

public class SoalNo6PemeriksaPalindrom {
    public static boolean apakahPalindrom(int x) {
        if (x < 0) {
            return false;
        }

        int bilanganAsli = x;
        long bilanganTerbalik = 0;

        while (x > 0) {
            int digitTerakhir = x % 10;
            bilanganTerbalik = (bilanganTerbalik * 10) + digitTerakhir;
            x /= 10;
        }

        return bilanganAsli == bilanganTerbalik;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan bilangan bulat: ");
            int x = input.nextInt();
            boolean hasil = apakahPalindrom(x);

            System.out.println("Input: x = " + x);
            System.out.println("Output: " + hasil);

            if (hasil) {
                System.out.println(x + " merupakan bilangan palindrom.");
            } else {
                System.out.println(x + " bukan bilangan palindrom.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Kesalahan: Input harus berupa bilangan bulat.");
        } finally {
            input.close();
        }
    }
}
