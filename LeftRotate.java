
public class LeftRotate {
    public static void main(String[] args) {
       int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        int n = arr.length;

        // 2. OPTIMIZATION: If K is 7 and N is 5, we only need to rotate 2 times.
        k = k % n; 

        // 3. REVERSE PART 1: Flip the first 'k' elements (1, 2 becomes 2, 1)
        reverse(arr, 0, k - 1);

        // 4. REVERSE PART 2: Flip the rest (3, 4, 5 becomes 5, 4, 3)
        reverse(arr, k, n - 1);

        // 5. REVERSE ALL: Flip the whole array (2, 1, 5, 4, 3 becomes 3, 4, 5, 1, 2)
        reverse(arr, 0, n - 1);
        
        // 6. PRINT RESULT
        for(int i : arr) System.out.print(i + " ");
    }

    // Helper function to swap elements (The "About Turn" logic)
    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}