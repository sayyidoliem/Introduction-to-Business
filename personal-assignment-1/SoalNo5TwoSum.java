import java.util.Arrays;

public class TwoSum {
    public static int[] cariDuaIndeks(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input tidak boleh kosong.");
        }

        if (nums.length < 2) {
            throw new IllegalArgumentException(
                    "Array harus memiliki minimal dua elemen.");
        }

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if ((long) nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        throw new IllegalArgumentException(
                "Tidak ada dua angka yang menghasilkan target " + target + ".");
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        try {
            int[] hasil = cariDuaIndeks(nums, target);

            System.out.println("Array: " + Arrays.toString(nums));
            System.out.println("Target: " + target);
            System.out.println("Indeks: " + Arrays.toString(hasil));
            System.out.println("Penjelasan: nums[" + hasil[0] + "] + nums["
                    + hasil[1] + "] = " + nums[hasil[0]] + " + "
                    + nums[hasil[1]] + " = " + target);
        } catch (IllegalArgumentException e) {
            System.out.println("Kesalahan: " + e.getMessage());
        }
    }
}
