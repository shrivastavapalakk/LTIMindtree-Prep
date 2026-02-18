public class majorityelement {
    public static int findMajorityElement(int[] nums) {
        int candidate = -1;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Verify candidate
        count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            }
        }

        if (count > nums.length / 2) {
            return candidate;
        } else {
            return -1; // No majority element
        }
    }

    public static void main(String[] args) {
        int[] array = {1, 1, 2, 2, 3, 3, 3};
        int majority = findMajorityElement(array);
        if (majority != -1) {
            System.out.println("Majority element is: " + majority);
        } else {
            System.out.println("No majority element found.");
        }
    }
}
