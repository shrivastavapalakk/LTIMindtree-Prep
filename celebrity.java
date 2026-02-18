import java.util.Stack;

public class celebrity {
    
    // Main celebrity finding function
    public static int findCelebrity(int[][] M, int n) {
        Stack<Integer> st = new Stack<>();

        // Step 1: Push all people into the stack
        for (int i = 0; i < n; i++) {
            st.push(i);
        }

        // Step 2: Eliminate non-celebrities
        while (st.size() > 1) {
            int A = st.pop();
            int B = st.pop();

            if (M[A][B] == 1) {
                // A knows B → A can't be a celebrity
                st.push(B);
            } else {
                // A doesn't know B → B can't be a celebrity
                st.push(A);
            }
        }

        // Step 3: Verify the final candidate
        int cand = st.pop();

        for (int i = 0; i < n; i++) {
            if (i != cand) {
                if (M[cand][i] == 1 || M[i][cand] == 0) {
                    return -1;
                }
            }
        }

        return cand;
    }

    // Main method for testing
    public static void main(String[] args) {
        int[][] M = {
            {0, 1, 0},
            {0, 0, 0},
            {0, 1, 0}
        };
        int n = M.length;

        int result = findCelebrity(M, n);
        if (result == -1)
            System.out.println("No celebrity found");
        else
            System.out.println("Celebrity is at index: " + result);
    }
}
