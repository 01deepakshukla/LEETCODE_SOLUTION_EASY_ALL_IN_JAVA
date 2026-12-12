import java.util.Arrays;

class Solution {
    /**
     * Q2. Maximum Product of Three Elements After One Replacement
     *
     * @param nums The input integer array.
     * @return The maximum possible product as a long.
     */
    public long maxProduct(int[] nums) {
        int n = nums.length;
        
        // We need at least 3 elements to form a product.
        // Although the problem implies n >= 3, it's good practice to check.
        if (n < 3) {
            // Or throw an exception, based on problem constraints
            return 0; 
        }

        // Sort the array to easily find the smallest and largest elements
        // Time complexity: O(n log n)
        Arrays.sort(nums);

        // --- Use long to prevent overflow ---
        // The replacement value
        long K = 100000L;

        // Get the smallest and largest elements
        long n1 = nums[0];
        long n2 = nums[1];
        
        long nk = nums[n - 1];
        long n_k_minus_1 = nums[n - 2];

        // --- Scenario 1: Product includes the new value R ---
        
        // Find the maximum product of two elements from the original array
        // This is either (smallest_neg * 2nd_smallest_neg) or (largest_pos * 2nd_largest_pos)
        long max_prod_2 = Math.max(n1 * n2, n_k_minus_1 * nk);

        // Find the minimum product of two elements from the original array
        // This will be (smallest_neg * largest_pos)
        long min_prod_2 = n1 * nk;

        // Candidate A: Replace one element with K (10^5) and multiply by max_prod_2
        long candA = K * max_prod_2;

        // Candidate B: Replace one element with -K (-10^5) and multiply by min_prod_2
        // (Multiplying min_prod_2 (negative) by -K (negative) gives a positive)
        long candB = -K * min_prod_2;

        // The answer is at least the max of these two candidates
        long maxAnswer = Math.max(candA, candB);

        // --- Scenario 2: Product does NOT include the new value ---
        // This is only possible if n > 3 (we replace a 4th, unused element).
        // If n == 3, we MUST replace one of the 3 elements, so this case is invalid.
        if (n > 3) {
            // We need the 3rd largest element
            long n_k_minus_2 = nums[n - 3];

            // Find the max product of three elements from the original array
            // Case 1: Three largest positives
            long prod_3_pos = n_k_minus_2 * n_k_minus_1 * nk;
            // Case 2: Two smallest negatives and one largest positive
            long prod_3_mix = n1 * n2 * nk;
            
            long candC = Math.max(prod_3_pos, prod_3_mix);

            // The final answer is the max of all valid candidates
            maxAnswer = Math.max(maxAnswer, candC);
        }

        // The problem description's example output (350000) seems to be a typo
        // for 3,500,000. This logic calculates the latter.
        // It also says "Return an integer", but the max product can be 10^15,
        // which requires a long.
        return maxAnswer;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        // Example 1: from the image
        int[] nums1 = {-5, 7, 0};
        // Sorted: [-5, 0, 7]. n = 3.
        // max_prod_2 = max(-5*0, 0*7) = 0
        // min_prod_2 = -5 * 7 = -35
        // candA = 100000 * 0 = 0
        // candB = -100000 * -35 = 3,500,000
        // n=3, so candC is invalid.
        // Result: max(0, 3500000) = 3,500,000
        System.out.println("Input: [-5, 7, 0] -> Output: " + sol.maxProduct(nums1)); 
        // Expected: 3500000 (Assuming example output 350000 is a typo)

        // Example 2: Three positives
        int[] nums2 = {1, 2, 3, 10};
        // Sorted: [1, 2, 3, 10]. n = 4.
        // candA = 100000 * (3 * 10) = 3,000,000
        // candB = -100000 * (1 * 10) = -1,000,000
        // candC = max(1*2*10, 2*3*10) = 60
        // Result: 3,000,000
        System.out.println("Input: [1, 2, 3, 10] -> Output: " + sol.maxProduct(nums2)); 

        // Example 3: Two negatives
        int[] nums3 = {-10, -5, 1, 2, 3};
        // Sorted: [-10, -5, 1, 2, 3]. n = 5.
        // max_prod_2 = max(-10*-5, 2*3) = max(50, 6) = 50
        // min_prod_2 = -10 * 3 = -30
        // candA = 100000 * 50 = 5,000,000
        // candB = -100000 * -30 = 3,000,000
        // candC = max(-10*-5*3, 1*2*3) = max(150, 6) = 150
        // Result: 5,000,000
        System.out.println("Input: [-10, -5, 1, 2, 3] -> Output: " + sol.maxProduct(nums3));
    }
}