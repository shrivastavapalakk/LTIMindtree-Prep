public class RepeatMissingOptimal {

    public static void findRepeatAndMissing(int[] nums) {
        int n = nums.length;
        long S = (long) n * (n + 1) / 2;           // Expected sum 1..n
        long S2 = (long) n * (n + 1) * (2 * n + 1) / 6; // Expected sum of squares

        long actualSum = 0;
        long actualSumSquares = 0;

        for (int num : nums) {
            actualSum += num;
            actualSumSquares += (long) num * num;
        }

        long x = S - actualSum;           // M - R
        long y = S2 - actualSumSquares;  // M^2 - R^2

        long MplusR = y / x;              // M + R

        int missing = (int) ((x + MplusR) / 2);
        int repeating = (int) ((MplusR - x) / 2);

        System.out.println("Missing Number = " + missing);
        System.out.println("Repeating Number = " + repeating);
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 5, 3};
        findRepeatAndMissing(arr);
    }
}
