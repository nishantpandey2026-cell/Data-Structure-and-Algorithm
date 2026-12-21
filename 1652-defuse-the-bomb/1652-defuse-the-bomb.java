
import java.util.Arrays;

class Solution {
    public int[] decrypt(int[] code, int k) {

        int n = code.length;
        int[] res = new int[n];
        if (k == 0) {
            Arrays.fill(res, 0);
            return res;
        }

        int sum = 0;
        //we need to calculate for each case if greater or less than zero
        if (k > 0) {

            // Calculate initial window sum
            for (int j = 1; j <= k; j++) {
                sum += code[j % n];
            }

            res[0] = sum;

            // Slide the window
            for (int i = 1; i < n; i++) {

                // Remove outgoing element
                sum -= code[i];

                // Add incoming element
                sum += code[(i + k) % n];

                res[i] = sum;
            }
        }

        // Case 3: k < 0
        else {

            // Calculate initial window sum
            for (int j = n + k; j < n; j++) {
                sum += code[j];
            }

            res[0] = sum;

            // Slide the window
            for (int i = 1; i < n; i++) {

                // Remove outgoing element
                sum -= code[(i + n + k - 1) % n];

                // Add incoming element
                sum += code[(i - 1 + n) % n];

                res[i] = sum;
            }
        }

        return res;
    }
}
