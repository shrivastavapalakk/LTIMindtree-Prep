public class MergeSortedArrays {

    // This function calculates the next gap value
    private static int nextGap(int gap) {
        if (gap <= 1) {
            return 0;  // If gap is 0 or 1, stop
        }
        // Otherwise, reduce the gap by half (ceiling division)
        return (gap / 2) + (gap % 2);
    }

    // This function merges two sorted arrays without extra space
    public static void merge(int[] arr1, int[] arr2, int n, int m) {
        int gap = nextGap(n + m);  // Initial gap based on total length

        while (gap > 0) {
            int i = 0;
            int j = gap;

            // Compare elements with given gap distance and swap if needed
            while (j < (n + m)) {

                // Both pointers in arr1
                if (i < n && j < n) {
                    if (arr1[i] > arr1[j]) {
                        int temp = arr1[i];
                        arr1[i] = arr1[j];
                        arr1[j] = temp;
                    }
                }
                // i in arr1, j in arr2
                else if (i < n && j >= n) {
                    if (arr1[i] > arr2[j - n]) {
                        int temp = arr1[i];
                        arr1[i] = arr2[j - n];
                        arr2[j - n] = temp;
                    }
                }
                // Both pointers in arr2
                else if (i >= n) {
                    if (arr2[i - n] > arr2[j - n]) {
                        int temp = arr2[i - n];
                        arr2[i - n] = arr2[j - n];
                        arr2[j - n] = temp;
                    }
                }

                i++;
                j++;
            }

            // Reduce gap and continue until gap is 0
            gap = nextGap(gap);
        }
    }

    // Main method: runs example
    public static void main(String[] args) {
        int[] arr1 = {1, 4, 7, 8, 10};
        int[] arr2 = {2, 3, 9};
        int n = arr1.length;
        int m = arr2.length;

        merge(arr1, arr2, n, m);  // Merge without extra space

        System.out.println("After merging:");
        System.out.print("arr1: ");
        for (int num : arr1) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("arr2: ");
        for (int num : arr2) {
            System.out.print(num + " ");
        }
    }
}
